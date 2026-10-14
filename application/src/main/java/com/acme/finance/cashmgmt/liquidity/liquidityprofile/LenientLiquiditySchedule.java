package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.text.Text;

/** A lenient liquidity schedule. Its code is unique within a tenant. */
public final class LenientLiquiditySchedule {
    private final String code;
    private final String name;
    private final String description;
    private final int valueDate;
    private final double approvalLimit;
    private final String phone;
    private final double ceiling;
    private final double margin;
    private LenientLiquidityScheduleStatus status;

    public LenientLiquiditySchedule(
            String code,
            String name,
            String description,
            int valueDate,
            double approvalLimit,
            String phone,
            double ceiling,
            double margin,
            LenientLiquidityScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.valueDate = valueDate;
        this.approvalLimit = approvalLimit;
        this.phone = phone;
        this.ceiling = ceiling;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getPhone() {
        return phone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getMargin() {
        return margin;
    }

    public LenientLiquidityScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientLiquidityScheduleStatus status) {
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

    public boolean canMoveTo(LenientLiquidityScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LenientLiquidityScheduleStatus.APPROVED || next == LenientLiquidityScheduleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == LenientLiquidityScheduleStatus.REJECTED;
            }
            case REJECTED -> {
                return next == LenientLiquidityScheduleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LenientLiquidityScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient liquidity schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lenient liquidity schedule", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) valueDate - approvalLimit) * 100.0) / 100.0;
    }

    public LenientLiquiditySchedule copy() {
        return new LenientLiquiditySchedule(
                code,
                name,
                description,
                valueDate,
                approvalLimit,
                phone,
                ceiling,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
