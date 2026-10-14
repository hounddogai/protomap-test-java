package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.text.Text;

/** A adaptive receipt claim as the receipt team keeps it. */
public final class AdaptiveReceiptClaim {
    private final String code;
    private String label;
    private int sequence;
    private final String notes;
    private final double threshold;
    private int revision;
    private int createdAt;
    private final boolean approved;
    private String externalRef;
    private AdaptiveReceiptClaimStatus status;

    public AdaptiveReceiptClaim(
            String code,
            String label,
            int sequence,
            String notes,
            double threshold,
            int revision,
            int createdAt,
            boolean approved,
            String externalRef,
            AdaptiveReceiptClaimStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.notes = notes;
        this.threshold = threshold;
        this.revision = revision;
        this.createdAt = createdAt;
        this.approved = approved;
        this.externalRef = externalRef;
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

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getNotes() {
        return notes;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public AdaptiveReceiptClaimStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveReceiptClaimStatus status) {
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

    public boolean canMoveTo(AdaptiveReceiptClaimStatus next) {
        switch (status) {
            case NEW -> {
                return next == AdaptiveReceiptClaimStatus.QUEUED || next == AdaptiveReceiptClaimStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveReceiptClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive receipt claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) createdAt - threshold) * 100.0) / 100.0;
    }

    public AdaptiveReceiptClaim copy() {
        return new AdaptiveReceiptClaim(
                code,
                label,
                sequence,
                notes,
                threshold,
                revision,
                createdAt,
                approved,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
