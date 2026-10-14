package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.text.Text;

/** A deferral review. Its code is unique within a tenant. */
public final class DeferralReview {
    private final String code;
    private String name;
    private final boolean visible;
    private final String category;
    private final double maximum;
    private int limit;
    private final boolean approved;
    private final double cost;
    private String checksum;
    private final int windowDays;
    private DeferralReviewStatus status;

    public DeferralReview(
            String code,
            String name,
            boolean visible,
            String category,
            double maximum,
            int limit,
            boolean approved,
            double cost,
            String checksum,
            int windowDays,
            DeferralReviewStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.category = category;
        this.maximum = maximum;
        this.limit = limit;
        this.approved = approved;
        this.cost = cost;
        this.checksum = checksum;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCategory() {
        return category;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getCost() {
        return cost;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public DeferralReviewStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralReviewStatus status) {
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

    public boolean canMoveTo(DeferralReviewStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DeferralReviewStatus.REJECTED || next == DeferralReviewStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == DeferralReviewStatus.REJECTED || next == DeferralReviewStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DeferralReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "deferral review", code);
    }

    public double weightedExposure() {
        return Math.round((double) windowDays * maximum * 100.0) / 100.0;
    }

    public DeferralReview copy() {
        return new DeferralReview(
                code,
                name,
                visible,
                category,
                maximum,
                limit,
                approved,
                cost,
                checksum,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
