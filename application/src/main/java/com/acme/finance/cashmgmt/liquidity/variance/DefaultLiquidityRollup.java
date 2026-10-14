package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.text.Text;

/** The record of a default liquidity rollup and its current status. */
public final class DefaultLiquidityRollup {
    private String code;
    private String title;
    private final double ceiling;
    private int sequence;
    private final int durationMinutes;
    private final String unit;
    private double cost;
    private final int batchSize;
    private int updatedAt;
    private DefaultLiquidityRollupStatus status;

    public DefaultLiquidityRollup(
            String code,
            String title,
            double ceiling,
            int sequence,
            int durationMinutes,
            String unit,
            double cost,
            int batchSize,
            int updatedAt,
            DefaultLiquidityRollupStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.sequence = sequence;
        this.durationMinutes = durationMinutes;
        this.unit = unit;
        this.cost = cost;
        this.batchSize = batchSize;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getUnit() {
        return unit;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public DefaultLiquidityRollupStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultLiquidityRollupStatus status) {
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

    public boolean canMoveTo(DefaultLiquidityRollupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DefaultLiquidityRollupStatus.RETIRED;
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
                return next == DefaultLiquidityRollupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultLiquidityRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default liquidity rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netTotal() {
        return Math.round((double) updatedAt * (double) batchSize * 100.0) / 100.0;
    }

    public DefaultLiquidityRollup copy() {
        return new DefaultLiquidityRollup(
                code,
                title,
                ceiling,
                sequence,
                durationMinutes,
                unit,
                cost,
                batchSize,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
