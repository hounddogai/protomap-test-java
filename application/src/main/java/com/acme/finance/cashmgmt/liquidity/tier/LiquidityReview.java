package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity review and its current status. */
public final class LiquidityReview {
    private String code;
    private final String name;
    private final String ownerId;
    private final double amount;
    private String region;
    private final String ledgerCode;
    private int startsAt;
    private LiquidityReviewStatus status;

    public LiquidityReview(
            String code,
            String name,
            String ownerId,
            double amount,
            String region,
            String ledgerCode,
            int startsAt,
            LiquidityReviewStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.amount = amount;
        this.region = region;
        this.ledgerCode = ledgerCode;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getAmount() {
        return amount;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public LiquidityReviewStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityReviewStatus status) {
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

    public boolean canMoveTo(LiquidityReviewStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netValue() {
        return Math.round(((double) startsAt + amount) * 100.0) / 100.0;
    }

    public LiquidityReview copy() {
        return new LiquidityReview(code, name, ownerId, amount, region, ledgerCode, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
