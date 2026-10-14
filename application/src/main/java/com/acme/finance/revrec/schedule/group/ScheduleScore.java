package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.text.Text;

/** One schedule score, with what the planners need to act on it. */
public final class ScheduleScore {
    private final String code;
    private String title;
    private final double threshold;
    private int capacity;
    private double interestRate;
    private ScheduleScoreStatus status;

    public ScheduleScore(
            String code,
            String title,
            double threshold,
            int capacity,
            double interestRate,
            ScheduleScoreStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.capacity = capacity;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public ScheduleScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ScheduleScoreStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ScheduleScoreStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "schedule score", code);
    }

    public double projectedLoad() {
        return Math.round((double) capacity * interestRate * 100.0) / 100.0;
    }

    public ScheduleScore copy() {
        return new ScheduleScore(code, title, threshold, capacity, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
