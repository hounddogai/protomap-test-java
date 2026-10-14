package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.text.Text;

/** A rolling liquidity group as the liquidity team keeps it. */
public final class RollingLiquidityGroup {
    private final String code;
    private final String title;
    private final String category;
    private final int capacity;
    private final String description;
    private RollingLiquidityGroupStatus status;

    public RollingLiquidityGroup(
            String code,
            String title,
            String category,
            int capacity,
            String description,
            RollingLiquidityGroupStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.capacity = capacity;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getDescription() {
        return description;
    }

    public RollingLiquidityGroupStatus getStatus() {
        return status;
    }

    public void setStatus(RollingLiquidityGroupStatus status) {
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

    public boolean canMoveTo(RollingLiquidityGroupStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingLiquidityGroupStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == RollingLiquidityGroupStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RollingLiquidityGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling liquidity group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling liquidity group", code);
    }

    public double measuredValue() {
        return (double) capacity;
    }

    public RollingLiquidityGroup copy() {
        return new RollingLiquidityGroup(code, title, category, capacity, description, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
