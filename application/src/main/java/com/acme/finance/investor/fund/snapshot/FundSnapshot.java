package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.kit.text.Text;

/** One fund snapshot, with what the planners need to act on it. */
public final class FundSnapshot {
    private final String code;
    private final String label;
    private final double approvalLimit;
    private int updatedAt;
    private final int quantity;
    private final int sequence;
    private FundSnapshotStatus status;

    public FundSnapshot(
            String code,
            String label,
            double approvalLimit,
            int updatedAt,
            int quantity,
            int sequence,
            FundSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.updatedAt = updatedAt;
        this.quantity = quantity;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getSequence() {
        return sequence;
    }

    public FundSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(FundSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundSnapshotStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == FundSnapshotStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == FundSnapshotStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FundSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) quantity - (double) sequence) * 100.0) / 100.0;
    }

    public FundSnapshot copy() {
        return new FundSnapshot(code, label, approvalLimit, updatedAt, quantity, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
