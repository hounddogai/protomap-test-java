package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a schedule target and its current status. */
public final class ScheduleTarget {
    private final String code;
    private final String name;
    private int createdAt;
    private final boolean visible;
    private double interestRate;
    private final double ratio;
    private int sequence;
    private final double threshold;
    private final int bookingDate;
    private ScheduleTargetStatus status;

    public ScheduleTarget(
            String code,
            String name,
            int createdAt,
            boolean visible,
            double interestRate,
            double ratio,
            int sequence,
            double threshold,
            int bookingDate,
            ScheduleTargetStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.visible = visible;
        this.interestRate = interestRate;
        this.ratio = ratio;
        this.sequence = sequence;
        this.threshold = threshold;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getRatio() {
        return ratio;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ScheduleTargetStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleTargetStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ScheduleTargetStatus.COMPLETED || next == ScheduleTargetStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ScheduleTargetStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedValue() {
        return Math.round(interestRate * (double) createdAt * 100.0) / 100.0;
    }

    public ScheduleTarget copy() {
        return new ScheduleTarget(
                code,
                name,
                createdAt,
                visible,
                interestRate,
                ratio,
                sequence,
                threshold,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
