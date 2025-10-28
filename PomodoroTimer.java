import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import java.util.TimerTask;

public class PomodoroTimer extends JFrame {

    private JLabel titleLabel, timerLabel, statusLabel;
    private JButton startButton, resetButton;
    private Timer timer;
    private int timeLeft;  // in seconds
    private boolean isRunning = false;
    private boolean isWorkSession = true;

    private static final int WORK_TIME = 25 * 60;  // 25 minutes
    private static final int BREAK_TIME = 5 * 60;  // 5 minutes

    public PomodoroTimer() {
        setTitle("Pomodoro Focus Timer 🍅");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // ----- Header -----
        titleLabel = new JLabel("Pomodoro Timer", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 22));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(new Color(230, 230, 250));
        add(titleLabel, BorderLayout.NORTH);

        // ----- Center -----
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(new Color(255, 245, 230));
        centerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        timerLabel = new JLabel("25:00", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Consolas", Font.BOLD, 60));
        timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        statusLabel = new JLabel("Work Time 🧠", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(Box.createVerticalStrut(40));
        centerPanel.add(timerLabel);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(statusLabel);
        centerPanel.add(Box.createVerticalStrut(30));
        add(centerPanel, BorderLayout.CENTER);

        // ----- Bottom -----
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(230, 230, 250));

        startButton = new JButton("▶ Start");
        resetButton = new JButton("⟳ Reset");

        startButton.setFont(new Font("Arial", Font.BOLD, 16));
        resetButton.setFont(new Font("Arial", Font.BOLD, 16));

        bottomPanel.add(startButton);
        bottomPanel.add(resetButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // ----- Listeners -----
        startButton.addActionListener(e -> toggleTimer());
        resetButton.addActionListener(e -> resetTimer());

        resetTimer();
        setVisible(true);
    }

    private void toggleTimer() {
        if (isRunning) {
            stopTimer();
        } else {
            startTimer();
        }
    }

    private void startTimer() {
        isRunning = true;
        startButton.setText("⏸ Pause");
        timer = new Timer();

        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (timeLeft > 0) {
                    timeLeft--;
                    updateTimerLabel();
                } else {
                    switchMode();
                }
            }
        }, 1000, 1000);
    }

    private void stopTimer() {
        if (timer != null) timer.cancel();
        isRunning = false;
        startButton.setText("▶ Start");
    }

    private void resetTimer() {
        stopTimer();
        isWorkSession = true;
        timeLeft = WORK_TIME;
        statusLabel.setText("Work Time 🧠");
        timerLabel.setText("25:00");
        getContentPane().setBackground(new Color(255, 245, 230));
    }

    private void switchMode() {
        stopTimer();
        if (isWorkSession) {
            JOptionPane.showMessageDialog(this, "Great job! Time for a 5-minute break ☕");
            isWorkSession = false;
            timeLeft = BREAK_TIME;
            statusLabel.setText("Break Time ☕");
            getContentPane().setBackground(new Color(200, 255, 200));
        } else {
            JOptionPane.showMessageDialog(this, "Break over! Let's focus again 💪");
            isWorkSession = true;
            timeLeft = WORK_TIME;
            statusLabel.setText("Work Time 🧠");
            getContentPane().setBackground(new Color(255, 245, 230));
        }
        updateTimerLabel();
        startTimer();
    }

    private void updateTimerLabel() {
        int minutes = timeLeft / 60;
        int seconds = timeLeft % 60;
        timerLabel.setText(String.format("%02d:%02d", minutes, seconds));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PomodoroTimer::new);
    }
}
