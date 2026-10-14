package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.text.Text;

/** A policy breach segment as the policy breach team keeps it. */
public final class PolicyBreachSegment {
    private String code;
    private final String label;
    private String externalRef;
    private final int batchSize;
    private int updatedAt;
    private PolicyBreachSegmentStatus status;

    public PolicyBreachSegment(
            String code,
            String label,
            String externalRef,
            int batchSize,
            int updatedAt,
            PolicyBreachSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.batchSize = batchSize;
        this.updatedAt = updatedAt;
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

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public PolicyBreachSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachSegmentStatus status) {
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

    public boolean canMoveTo(PolicyBreachSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PolicyBreachSegmentStatus.SCHEDULED || next == PolicyBreachSegmentStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == PolicyBreachSegmentStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == PolicyBreachSegmentStatus.COMPLETED || next == PolicyBreachSegmentStatus.CANCELLED;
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

    public void moveTo(PolicyBreachSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "policy breach segment", code);
    }

    public double netVolume() {
        return Math.round(((double) updatedAt + (double) batchSize) * 100.0) / 100.0;
    }

    public PolicyBreachSegment copy() {
        return new PolicyBreachSegment(code, label, externalRef, batchSize, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
