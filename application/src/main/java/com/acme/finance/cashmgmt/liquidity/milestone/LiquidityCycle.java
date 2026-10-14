package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.text.Text;

/** A liquidity cycle as the liquidity team keeps it. */
public final class LiquidityCycle {
    private final String code;
    private final String label;
    private final String source;
    private int createdAt;
    private final int graceDays;
    private final String unit;
    private final double floorValue;
    private final int valueDate;
    private final double score;
    private LiquidityCycleStatus status;

    public LiquidityCycle(
            String code,
            String label,
            String source,
            int createdAt,
            int graceDays,
            String unit,
            double floorValue,
            int valueDate,
            double score,
            LiquidityCycleStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.createdAt = createdAt;
        this.graceDays = graceDays;
        this.unit = unit;
        this.floorValue = floorValue;
        this.valueDate = valueDate;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getUnit() {
        return unit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getScore() {
        return score;
    }

    public LiquidityCycleStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityCycleStatus status) {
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

    public boolean canMoveTo(LiquidityCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == LiquidityCycleStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == LiquidityCycleStatus.SUSPENDED || next == LiquidityCycleStatus.CLOSED;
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

    public void moveTo(LiquidityCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveLoad() {
        return Math.round((double) createdAt * score * 100.0) / 100.0;
    }

    public LiquidityCycle copy() {
        return new LiquidityCycle(
                code,
                label,
                source,
                createdAt,
                graceDays,
                unit,
                floorValue,
                valueDate,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
