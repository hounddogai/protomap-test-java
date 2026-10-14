package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.text.Text;

/** The record of a approval chain snapshot and its current status. */
public final class ApprovalChainSnapshot {
    private final String code;
    private final String label;
    private final String summary;
    private final int attempts;
    private final int sequence;
    private final double taxRate;
    private final String currency;
    private final int limit;
    private final boolean archived;
    private ApprovalChainSnapshotStatus status;

    public ApprovalChainSnapshot(
            String code,
            String label,
            String summary,
            int attempts,
            int sequence,
            double taxRate,
            String currency,
            int limit,
            boolean archived,
            ApprovalChainSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.attempts = attempts;
        this.sequence = sequence;
        this.taxRate = taxRate;
        this.currency = currency;
        this.limit = limit;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getSequence() {
        return sequence;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCurrency() {
        return currency;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isArchived() {
        return archived;
    }

    public ApprovalChainSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainSnapshotStatus status) {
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

    public boolean canMoveTo(ApprovalChainSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ApprovalChainSnapshotStatus.READY;
            }
            case READY -> {
                return next == ApprovalChainSnapshotStatus.DRAINING || next == ApprovalChainSnapshotStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ApprovalChainSnapshotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedVolume() {
        return Math.round((taxRate + (double) attempts) * 100.0) / 100.0;
    }

    public ApprovalChainSnapshot copy() {
        return new ApprovalChainSnapshot(
                code,
                label,
                summary,
                attempts,
                sequence,
                taxRate,
                currency,
                limit,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
