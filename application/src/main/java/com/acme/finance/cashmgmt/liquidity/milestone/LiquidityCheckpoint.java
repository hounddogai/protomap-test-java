package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity checkpoint and its current status. */
public final class LiquidityCheckpoint {
    private final String code;
    private final String label;
    private final int tenorDays;
    private final int priority;
    private final String currency;
    private final int capacity;
    private final int graceDays;
    private final double approvalLimit;
    private LiquidityCheckpointStatus status;

    public LiquidityCheckpoint(
            String code,
            String label,
            int tenorDays,
            int priority,
            String currency,
            int capacity,
            int graceDays,
            double approvalLimit,
            LiquidityCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.priority = priority;
        this.currency = currency;
        this.capacity = capacity;
        this.graceDays = graceDays;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getPriority() {
        return priority;
    }

    public String getCurrency() {
        return currency;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public LiquidityCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityCheckpointStatus status) {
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

    public boolean canMoveTo(LiquidityCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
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
                return next == LiquidityCheckpointStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) priority - (double) capacity) * 100.0) / 100.0;
    }

    public LiquidityCheckpoint copy() {
        return new LiquidityCheckpoint(
                code,
                label,
                tenorDays,
                priority,
                currency,
                capacity,
                graceDays,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
