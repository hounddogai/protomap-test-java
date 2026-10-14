package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.text.Text;

/** A global lease milestone as the lease team keeps it. */
public final class GlobalLeaseMilestone {
    private String code;
    private final String label;
    private int durationMinutes;
    private int capacity;
    private final int priority;
    private int tenorDays;
    private final int graceDays;
    private final double floorValue;
    private final double minimum;
    private final int retries;
    private final double score;
    private GlobalLeaseMilestoneStatus status;

    public GlobalLeaseMilestone(
            String code,
            String label,
            int durationMinutes,
            int capacity,
            int priority,
            int tenorDays,
            int graceDays,
            double floorValue,
            double minimum,
            int retries,
            double score,
            GlobalLeaseMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.priority = priority;
        this.tenorDays = tenorDays;
        this.graceDays = graceDays;
        this.floorValue = floorValue;
        this.minimum = minimum;
        this.retries = retries;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getPriority() {
        return priority;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getRetries() {
        return retries;
    }

    public double getScore() {
        return score;
    }

    public GlobalLeaseMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalLeaseMilestoneStatus status) {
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

    public boolean canMoveTo(GlobalLeaseMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == GlobalLeaseMilestoneStatus.GRANTED || next == GlobalLeaseMilestoneStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalLeaseMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global lease milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) tenorDays + (double) durationMinutes) * 100.0) / 100.0;
    }

    public GlobalLeaseMilestone copy() {
        return new GlobalLeaseMilestone(
                code,
                label,
                durationMinutes,
                capacity,
                priority,
                tenorDays,
                graceDays,
                floorValue,
                minimum,
                retries,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
