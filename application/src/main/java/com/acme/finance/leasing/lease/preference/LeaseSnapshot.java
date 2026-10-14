package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.text.Text;

/** A lease snapshot. Its code is unique within a tenant. */
public final class LeaseSnapshot {
    private final String code;
    private final String name;
    private final boolean archived;
    private final int priority;
    private final double amount;
    private final double approvalLimit;
    private final double minimum;
    private final int valueDate;
    private final int tenorDays;
    private final String glAccount;
    private LeaseSnapshotStatus status;

    public LeaseSnapshot(
            String code,
            String name,
            boolean archived,
            int priority,
            double amount,
            double approvalLimit,
            double minimum,
            int valueDate,
            int tenorDays,
            String glAccount,
            LeaseSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.priority = priority;
        this.amount = amount;
        this.approvalLimit = approvalLimit;
        this.minimum = minimum;
        this.valueDate = valueDate;
        this.tenorDays = tenorDays;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getPriority() {
        return priority;
    }

    public double getAmount() {
        return amount;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public LeaseSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseSnapshotStatus status) {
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

    public boolean canMoveTo(LeaseSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == LeaseSnapshotStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == LeaseSnapshotStatus.COMPLETED || next == LeaseSnapshotStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LeaseSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lease snapshot", code);
    }

    public double effectiveValue() {
        return Math.round((minimum - (double) tenorDays) * 100.0) / 100.0;
    }

    public LeaseSnapshot copy() {
        return new LeaseSnapshot(
                code,
                name,
                archived,
                priority,
                amount,
                approvalLimit,
                minimum,
                valueDate,
                tenorDays,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
