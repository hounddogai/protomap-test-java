package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;

/** The record of a tiered sweep review and its current status. */
public final class TieredSweepReview {
    private final String code;
    private final String name;
    private final boolean active;
    private final String currency;
    private final double cost;
    private final String channel;
    private final double principal;
    private final String reviewer;
    private int version;
    private final double interestRate;
    private final int quantity;
    private TieredSweepReviewStatus status;

    public TieredSweepReview(
            String code,
            String name,
            boolean active,
            String currency,
            double cost,
            String channel,
            double principal,
            String reviewer,
            int version,
            double interestRate,
            int quantity,
            TieredSweepReviewStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.currency = currency;
        this.cost = cost;
        this.channel = channel;
        this.principal = principal;
        this.reviewer = reviewer;
        this.version = version;
        this.interestRate = interestRate;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public String getCurrency() {
        return currency;
    }

    public double getCost() {
        return cost;
    }

    public String getChannel() {
        return channel;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getQuantity() {
        return quantity;
    }

    public TieredSweepReviewStatus getStatus() {
        return status;
    }

    public void setStatus(TieredSweepReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredSweepReviewStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TieredSweepReviewStatus.PUBLISHED || next == TieredSweepReviewStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == TieredSweepReviewStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == TieredSweepReviewStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TieredSweepReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered sweep review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round(cost * principal * 100.0) / 100.0;
    }

    public TieredSweepReview copy() {
        return new TieredSweepReview(
                code,
                name,
                active,
                currency,
                cost,
                channel,
                principal,
                reviewer,
                version,
                interestRate,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
