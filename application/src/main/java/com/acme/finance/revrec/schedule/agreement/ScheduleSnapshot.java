package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a schedule snapshot and its current status. */
public final class ScheduleSnapshot {
    private String code;
    private final String name;
    private final int limit;
    private double ratio;
    private final double cost;
    private String label;
    private int attempts;
    private final int bookingDate;
    private ScheduleSnapshotStatus status;

    public ScheduleSnapshot(
            String code,
            String name,
            int limit,
            double ratio,
            double cost,
            String label,
            int attempts,
            int bookingDate,
            ScheduleSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.ratio = ratio;
        this.cost = cost;
        this.label = label;
        this.attempts = attempts;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getCost() {
        return cost;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ScheduleSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ScheduleSnapshotStatus.DRAINING || next == ScheduleSnapshotStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduleSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double netVolume() {
        return Math.round(((double) attempts - (double) bookingDate) * 100.0) / 100.0;
    }

    public ScheduleSnapshot copy() {
        return new ScheduleSnapshot(code, name, limit, ratio, cost, label, attempts, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
