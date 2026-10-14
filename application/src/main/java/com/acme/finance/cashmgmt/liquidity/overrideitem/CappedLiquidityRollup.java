package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.text.Text;

/** One capped liquidity rollup, with what the planners need to act on it. */
public final class CappedLiquidityRollup {
    private final String code;
    private final String label;
    private final double floorValue;
    private final double maximum;
    private final double approvalLimit;
    private int expiresAt;
    private CappedLiquidityRollupStatus status;

    public CappedLiquidityRollup(
            String code,
            String label,
            double floorValue,
            double maximum,
            double approvalLimit,
            int expiresAt,
            CappedLiquidityRollupStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.maximum = maximum;
        this.approvalLimit = approvalLimit;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public CappedLiquidityRollupStatus getStatus() {
        return status;
    }

    public void setStatus(CappedLiquidityRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedLiquidityRollupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CappedLiquidityRollupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedLiquidityRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped liquidity rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveValue() {
        return Math.round((floorValue + approvalLimit) * 100.0) / 100.0;
    }

    public CappedLiquidityRollup copy() {
        return new CappedLiquidityRollup(code, label, floorValue, maximum, approvalLimit, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
