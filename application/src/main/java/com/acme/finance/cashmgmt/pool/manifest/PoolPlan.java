package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.text.Text;

/** One pool plan, with what the planners need to act on it. */
public final class PoolPlan {
    private final String code;
    private final String label;
    private final double fxRate;
    private final String checksum;
    private final boolean visible;
    private final double ratio;
    private final int capacity;
    private PoolPlanStatus status;

    public PoolPlan(
            String code,
            String label,
            double fxRate,
            String checksum,
            boolean visible,
            double ratio,
            int capacity,
            PoolPlanStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.checksum = checksum;
        this.visible = visible;
        this.ratio = ratio;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getRatio() {
        return ratio;
    }

    public int getCapacity() {
        return capacity;
    }

    public PoolPlanStatus getStatus() {
        return status;
    }

    public void setStatus(PoolPlanStatus status) {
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

    public boolean canMoveTo(PoolPlanStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PoolPlanStatus.REJECTED || next == PoolPlanStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PoolPlanStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PoolPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) capacity + fxRate) * 100.0) / 100.0;
    }

    public PoolPlan copy() {
        return new PoolPlan(code, label, fxRate, checksum, visible, ratio, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
