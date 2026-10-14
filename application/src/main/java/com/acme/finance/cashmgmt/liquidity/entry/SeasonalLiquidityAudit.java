package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.text.Text;

/** A seasonal liquidity audit. Its code is unique within a tenant. */
public final class SeasonalLiquidityAudit {
    private final String code;
    private final String name;
    private double floorValue;
    private String timezone;
    private double ratio;
    private double approvalLimit;
    private final String phone;
    private SeasonalLiquidityAuditStatus status;

    public SeasonalLiquidityAudit(
            String code,
            String name,
            double floorValue,
            String timezone,
            double ratio,
            double approvalLimit,
            String phone,
            SeasonalLiquidityAuditStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.timezone = timezone;
        this.ratio = ratio;
        this.approvalLimit = approvalLimit;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getPhone() {
        return phone;
    }

    public SeasonalLiquidityAuditStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalLiquidityAuditStatus status) {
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

    public boolean canMoveTo(SeasonalLiquidityAuditStatus next) {
        switch (status) {
            case CREATED -> {
                return next == SeasonalLiquidityAuditStatus.VALIDATED || next == SeasonalLiquidityAuditStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == SeasonalLiquidityAuditStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalLiquidityAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal liquidity audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedVolume() {
        return Math.round((ratio - approvalLimit) * 100.0) / 100.0;
    }

    public SeasonalLiquidityAudit copy() {
        return new SeasonalLiquidityAudit(code, name, floorValue, timezone, ratio, approvalLimit, phone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
