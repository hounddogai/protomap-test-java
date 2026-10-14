package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.text.Text;

/** One fallback purchase card snapshot, with what the planners need to act on it. */
public final class FallbackPurchaseCardSnapshot {
    private final String code;
    private String label;
    private String timezone;
    private int tenorDays;
    private final int quantity;
    private int sequence;
    private int revision;
    private final double amount;
    private FallbackPurchaseCardSnapshotStatus status;

    public FallbackPurchaseCardSnapshot(
            String code,
            String label,
            String timezone,
            int tenorDays,
            int quantity,
            int sequence,
            int revision,
            double amount,
            FallbackPurchaseCardSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.tenorDays = tenorDays;
        this.quantity = quantity;
        this.sequence = sequence;
        this.revision = revision;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getAmount() {
        return amount;
    }

    public FallbackPurchaseCardSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPurchaseCardSnapshotStatus status) {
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

    public boolean canMoveTo(FallbackPurchaseCardSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackPurchaseCardSnapshotStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FallbackPurchaseCardSnapshotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackPurchaseCardSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback purchase card snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round((amount + (double) sequence) * 100.0) / 100.0;
    }

    public FallbackPurchaseCardSnapshot copy() {
        return new FallbackPurchaseCardSnapshot(
                code,
                label,
                timezone,
                tenorDays,
                quantity,
                sequence,
                revision,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
