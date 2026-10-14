package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled deferral adjustment and its current status. */
public final class ScheduledDeferralAdjustment {
    private final String code;
    private final String label;
    private int revision;
    private final String category;
    private final int sequence;
    private ScheduledDeferralAdjustmentStatus status;

    public ScheduledDeferralAdjustment(
            String code,
            String label,
            int revision,
            String category,
            int sequence,
            ScheduledDeferralAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.category = category;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCategory() {
        return category;
    }

    public int getSequence() {
        return sequence;
    }

    public ScheduledDeferralAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledDeferralAdjustmentStatus status) {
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

    public boolean canMoveTo(ScheduledDeferralAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledDeferralAdjustmentStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == ScheduledDeferralAdjustmentStatus.IN_PROGRESS || next == ScheduledDeferralAdjustmentStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ScheduledDeferralAdjustmentStatus.COMPLETED || next == ScheduledDeferralAdjustmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ScheduledDeferralAdjustmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledDeferralAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled deferral adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((double) revision * (double) sequence * 100.0) / 100.0;
    }

    public ScheduledDeferralAdjustment copy() {
        return new ScheduledDeferralAdjustment(code, label, revision, category, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
