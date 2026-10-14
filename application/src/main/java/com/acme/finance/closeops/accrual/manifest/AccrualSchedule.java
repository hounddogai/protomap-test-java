package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.text.Text;

/** One accrual schedule, with what the planners need to act on it. */
public final class AccrualSchedule {
    private final String code;
    private String title;
    private String notes;
    private final double interestRate;
    private final int attempts;
    private AccrualScheduleStatus status;

    public AccrualSchedule(
            String code,
            String title,
            String notes,
            double interestRate,
            int attempts,
            AccrualScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.interestRate = interestRate;
        this.attempts = attempts;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public AccrualScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualScheduleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == AccrualScheduleStatus.ACTIVE || next == AccrualScheduleStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == AccrualScheduleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AccrualScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedValue() {
        return Math.round((interestRate + (double) attempts) * 100.0) / 100.0;
    }

    public AccrualSchedule copy() {
        return new AccrualSchedule(code, title, notes, interestRate, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
