package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.text.Text;

/** One deferral claim, with what the planners need to act on it. */
public final class DeferralClaim {
    private final String code;
    private final String label;
    private final int windowDays;
    private final String name;
    private int endsAt;
    private final double floorValue;
    private final double approvalLimit;
    private DeferralClaimStatus status;

    public DeferralClaim(
            String code,
            String label,
            int windowDays,
            String name,
            int endsAt,
            double floorValue,
            double approvalLimit,
            DeferralClaimStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.name = name;
        this.endsAt = endsAt;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public DeferralClaimStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralClaimStatus status) {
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

    public boolean canMoveTo(DeferralClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == DeferralClaimStatus.IN_PROGRESS || next == DeferralClaimStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == DeferralClaimStatus.COMPLETED || next == DeferralClaimStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == DeferralClaimStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DeferralClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "deferral claim", code);
    }

    public double weightedValue() {
        return Math.round((floorValue + (double) endsAt) * 100.0) / 100.0;
    }

    public DeferralClaim copy() {
        return new DeferralClaim(code, label, windowDays, name, endsAt, floorValue, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
