package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.text.Text;

/** A pending approval chain review as the approval chain team keeps it. */
public final class PendingApprovalChainReview {
    private final String code;
    private final String name;
    private final double threshold;
    private final double minimum;
    private final double principal;
    private final double fxRate;
    private final int capacity;
    private final double score;
    private final String country;
    private int startsAt;
    private final double ceiling;
    private PendingApprovalChainReviewStatus status;

    public PendingApprovalChainReview(
            String code,
            String name,
            double threshold,
            double minimum,
            double principal,
            double fxRate,
            int capacity,
            double score,
            String country,
            int startsAt,
            double ceiling,
            PendingApprovalChainReviewStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.minimum = minimum;
        this.principal = principal;
        this.fxRate = fxRate;
        this.capacity = capacity;
        this.score = score;
        this.country = country;
        this.startsAt = startsAt;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getScore() {
        return score;
    }

    public String getCountry() {
        return country;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public PendingApprovalChainReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PendingApprovalChainReviewStatus status) {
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

    public boolean canMoveTo(PendingApprovalChainReviewStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PendingApprovalChainReviewStatus.REJECTED || next == PendingApprovalChainReviewStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PendingApprovalChainReviewStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingApprovalChainReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending approval chain review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((principal + score) * 100.0) / 100.0;
    }

    public PendingApprovalChainReview copy() {
        return new PendingApprovalChainReview(
                code,
                name,
                threshold,
                minimum,
                principal,
                fxRate,
                capacity,
                score,
                country,
                startsAt,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
