package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.text.Text;

/** A covenant snapshot as the covenant team keeps it. */
public final class CovenantSnapshot {
    private final String code;
    private final String label;
    private final boolean pinned;
    private double discount;
    private final boolean active;
    private final int priority;
    private double rate;
    private CovenantSnapshotStatus status;

    public CovenantSnapshot(
            String code,
            String label,
            boolean pinned,
            double discount,
            boolean active,
            int priority,
            double rate,
            CovenantSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.discount = discount;
        this.active = active;
        this.priority = priority;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public boolean isActive() {
        return active;
    }

    public int getPriority() {
        return priority;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public CovenantSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantSnapshotStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CovenantSnapshotStatus.DONE;
            }
            case DONE -> {
                return next == CovenantSnapshotStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CovenantSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant snapshot", code);
    }

    public double projectedValue() {
        return Math.round((rate + (double) priority) * 100.0) / 100.0;
    }

    public CovenantSnapshot copy() {
        return new CovenantSnapshot(code, label, pinned, discount, active, priority, rate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
