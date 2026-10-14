package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal liquidity checkpoint and its current status. */
public final class SeasonalLiquidityCheckpoint {
    private String code;
    private String label;
    private int endsAt;
    private final double rate;
    private final int updatedAt;
    private final int batchSize;
    private final int limit;
    private final double principal;
    private final int quantity;
    private int version;
    private SeasonalLiquidityCheckpointStatus status;

    public SeasonalLiquidityCheckpoint(
            String code,
            String label,
            int endsAt,
            double rate,
            int updatedAt,
            int batchSize,
            int limit,
            double principal,
            int quantity,
            int version,
            SeasonalLiquidityCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.rate = rate;
        this.updatedAt = updatedAt;
        this.batchSize = batchSize;
        this.limit = limit;
        this.principal = principal;
        this.quantity = quantity;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRate() {
        return rate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getLimit() {
        return limit;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public SeasonalLiquidityCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalLiquidityCheckpointStatus status) {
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

    public boolean canMoveTo(SeasonalLiquidityCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SeasonalLiquidityCheckpointStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == SeasonalLiquidityCheckpointStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == SeasonalLiquidityCheckpointStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == SeasonalLiquidityCheckpointStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalLiquidityCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal liquidity checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveTotal() {
        return Math.round((double) limit * (double) version * 100.0) / 100.0;
    }

    public SeasonalLiquidityCheckpoint copy() {
        return new SeasonalLiquidityCheckpoint(
                code,
                label,
                endsAt,
                rate,
                updatedAt,
                batchSize,
                limit,
                principal,
                quantity,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
