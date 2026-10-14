package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.text.Text;

/** A regional accrual claim. Its code is unique within a tenant. */
public final class RegionalAccrualClaim {
    private final String code;
    private final String name;
    private int createdAt;
    private final double approvalLimit;
    private final int sequence;
    private final double threshold;
    private final int startsAt;
    private final String phone;
    private final String reviewer;
    private final int retries;
    private RegionalAccrualClaimStatus status;

    public RegionalAccrualClaim(
            String code,
            String name,
            int createdAt,
            double approvalLimit,
            int sequence,
            double threshold,
            int startsAt,
            String phone,
            String reviewer,
            int retries,
            RegionalAccrualClaimStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.approvalLimit = approvalLimit;
        this.sequence = sequence;
        this.threshold = threshold;
        this.startsAt = startsAt;
        this.phone = phone;
        this.reviewer = reviewer;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getSequence() {
        return sequence;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public String getPhone() {
        return phone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRetries() {
        return retries;
    }

    public RegionalAccrualClaimStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAccrualClaimStatus status) {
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

    public boolean canMoveTo(RegionalAccrualClaimStatus next) {
        switch (status) {
            case NEW -> {
                return next == RegionalAccrualClaimStatus.RUNNING || next == RegionalAccrualClaimStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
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

    public void moveTo(RegionalAccrualClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional accrual claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional accrual claim", code);
    }

    public double weightedValue() {
        return Math.round(threshold * (double) createdAt * 100.0) / 100.0;
    }

    public RegionalAccrualClaim copy() {
        return new RegionalAccrualClaim(
                code,
                name,
                createdAt,
                approvalLimit,
                sequence,
                threshold,
                startsAt,
                phone,
                reviewer,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
