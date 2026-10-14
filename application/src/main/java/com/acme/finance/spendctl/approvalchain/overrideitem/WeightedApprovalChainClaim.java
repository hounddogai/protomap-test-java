package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.text.Text;

/** One weighted approval chain claim, with what the planners need to act on it. */
public final class WeightedApprovalChainClaim {
    private final String code;
    private String title;
    private int createdAt;
    private final boolean approved;
    private final boolean visible;
    private final String ledgerCode;
    private final double threshold;
    private String timezone;
    private WeightedApprovalChainClaimStatus status;

    public WeightedApprovalChainClaim(
            String code,
            String title,
            int createdAt,
            boolean approved,
            boolean visible,
            String ledgerCode,
            double threshold,
            String timezone,
            WeightedApprovalChainClaimStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.approved = approved;
        this.visible = visible;
        this.ledgerCode = ledgerCode;
        this.threshold = threshold;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public boolean isVisible() {
        return visible;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public WeightedApprovalChainClaimStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedApprovalChainClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedApprovalChainClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == WeightedApprovalChainClaimStatus.ACTIVE || next == WeightedApprovalChainClaimStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == WeightedApprovalChainClaimStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedApprovalChainClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted approval chain claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedExposure() {
        return Math.round(((double) createdAt + threshold) * 100.0) / 100.0;
    }

    public WeightedApprovalChainClaim copy() {
        return new WeightedApprovalChainClaim(
                code,
                title,
                createdAt,
                approved,
                visible,
                ledgerCode,
                threshold,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
