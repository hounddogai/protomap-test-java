package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.text.Text;

/** The record of a weighted liquidity profile and its current status. */
public final class WeightedLiquidityProfile {
    private final String code;
    private String name;
    private final double threshold;
    private double fxRate;
    private String description;
    private String counterparty;
    private int startsAt;
    private final double cost;
    private final double maximum;
    private final String currency;
    private final double score;
    private WeightedLiquidityProfileStatus status;

    public WeightedLiquidityProfile(
            String code,
            String name,
            double threshold,
            double fxRate,
            String description,
            String counterparty,
            int startsAt,
            double cost,
            double maximum,
            String currency,
            double score,
            WeightedLiquidityProfileStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.fxRate = fxRate;
        this.description = description;
        this.counterparty = counterparty;
        this.startsAt = startsAt;
        this.cost = cost;
        this.maximum = maximum;
        this.currency = currency;
        this.score = score;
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

    public double getThreshold() {
        return threshold;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getCost() {
        return cost;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCurrency() {
        return currency;
    }

    public double getScore() {
        return score;
    }

    public WeightedLiquidityProfileStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedLiquidityProfileStatus status) {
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

    public boolean canMoveTo(WeightedLiquidityProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WeightedLiquidityProfileStatus.ACTIVE || next == WeightedLiquidityProfileStatus.CLOSED;
            }
            case PENDING -> {
                return next == WeightedLiquidityProfileStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == WeightedLiquidityProfileStatus.SUSPENDED || next == WeightedLiquidityProfileStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedLiquidityProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted liquidity profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedVolume() {
        return Math.round((score - (double) startsAt) * 100.0) / 100.0;
    }

    public WeightedLiquidityProfile copy() {
        return new WeightedLiquidityProfile(
                code,
                name,
                threshold,
                fxRate,
                description,
                counterparty,
                startsAt,
                cost,
                maximum,
                currency,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
