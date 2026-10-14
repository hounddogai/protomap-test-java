package com.acme.finance.regreport.statutoryreturn.snapshot;

import com.acme.finance.kit.text.Text;

/** A statutory return snapshot. Its code is unique within a tenant. */
public final class StatutoryReturnSnapshot {
    private String code;
    private String label;
    private final int quantity;
    private String timezone;
    private double budget;
    private StatutoryReturnSnapshotStatus status;

    public StatutoryReturnSnapshot(
            String code,
            String label,
            int quantity,
            String timezone,
            double budget,
            StatutoryReturnSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.timezone = timezone;
        this.budget = budget;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public StatutoryReturnSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StatutoryReturnSnapshotStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netLoad() {
        return Math.round(budget * (double) quantity * 100.0) / 100.0;
    }

    public StatutoryReturnSnapshot copy() {
        return new StatutoryReturnSnapshot(code, label, quantity, timezone, budget, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
