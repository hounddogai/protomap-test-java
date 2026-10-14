package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.text.Text;

/** One approval chain exception, with what the planners need to act on it. */
public final class ApprovalChainException {
    private final String code;
    private final String title;
    private final double ratio;
    private final double amount;
    private final String region;
    private final String ownerId;
    private ApprovalChainExceptionStatus status;

    public ApprovalChainException(
            String code,
            String title,
            double ratio,
            double amount,
            String region,
            String ownerId,
            ApprovalChainExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.amount = amount;
        this.region = region;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public double getAmount() {
        return amount;
    }

    public String getRegion() {
        return region;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ApprovalChainExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainExceptionStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ApprovalChainExceptionStatus.REVOKED || next == ApprovalChainExceptionStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round((amount - ratio) * 100.0) / 100.0;
    }

    public ApprovalChainException copy() {
        return new ApprovalChainException(code, title, ratio, amount, region, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
