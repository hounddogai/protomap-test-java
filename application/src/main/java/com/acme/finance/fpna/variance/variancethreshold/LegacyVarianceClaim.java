package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.text.Text;

/** One legacy variance claim, with what the planners need to act on it. */
public final class LegacyVarianceClaim {
    private final String code;
    private final String label;
    private int version;
    private final double taxRate;
    private final double interestRate;
    private final boolean pinned;
    private final double approvalLimit;
    private int createdAt;
    private final String segment;
    private final boolean visible;
    private LegacyVarianceClaimStatus status;

    public LegacyVarianceClaim(
            String code,
            String label,
            int version,
            double taxRate,
            double interestRate,
            boolean pinned,
            double approvalLimit,
            int createdAt,
            String segment,
            boolean visible,
            LegacyVarianceClaimStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.taxRate = taxRate;
        this.interestRate = interestRate;
        this.pinned = pinned;
        this.approvalLimit = approvalLimit;
        this.createdAt = createdAt;
        this.segment = segment;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isVisible() {
        return visible;
    }

    public LegacyVarianceClaimStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyVarianceClaimStatus status) {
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

    public boolean canMoveTo(LegacyVarianceClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LegacyVarianceClaimStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == LegacyVarianceClaimStatus.COMPLETED || next == LegacyVarianceClaimStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == LegacyVarianceClaimStatus.COMPLETED || next == LegacyVarianceClaimStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == LegacyVarianceClaimStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LegacyVarianceClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy variance claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy variance claim", code);
    }

    public double weightedLoad() {
        return Math.round((taxRate - (double) version) * 100.0) / 100.0;
    }

    public LegacyVarianceClaim copy() {
        return new LegacyVarianceClaim(
                code,
                label,
                version,
                taxRate,
                interestRate,
                pinned,
                approvalLimit,
                createdAt,
                segment,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
