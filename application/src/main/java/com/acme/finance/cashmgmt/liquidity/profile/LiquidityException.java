package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.text.Text;

/** A liquidity exception as the liquidity team keeps it. */
public final class LiquidityException {
    private String code;
    private String name;
    private final double ceiling;
    private String unit;
    private double approvalLimit;
    private LiquidityExceptionStatus status;

    public LiquidityException(
            String code,
            String name,
            double ceiling,
            String unit,
            double approvalLimit,
            LiquidityExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.unit = unit;
        this.approvalLimit = approvalLimit;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public LiquidityExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityExceptionStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LiquidityExceptionStatus.RUNNING;
            }
            case RUNNING -> {
                return next == LiquidityExceptionStatus.DONE || next == LiquidityExceptionStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedLoad() {
        return Math.round((ceiling + approvalLimit) * 100.0) / 100.0;
    }

    public LiquidityException copy() {
        return new LiquidityException(code, name, ceiling, unit, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
