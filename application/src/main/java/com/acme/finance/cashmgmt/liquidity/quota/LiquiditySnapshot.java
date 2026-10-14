package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.text.Text;

/** A liquidity snapshot. Its code is unique within a tenant. */
public final class LiquiditySnapshot {
    private String code;
    private final String label;
    private final int valueDate;
    private final double principal;
    private final double fxRate;
    private String unit;
    private String costCenter;
    private final String region;
    private double budget;
    private LiquiditySnapshotStatus status;

    public LiquiditySnapshot(
            String code,
            String label,
            int valueDate,
            double principal,
            double fxRate,
            String unit,
            String costCenter,
            String region,
            double budget,
            LiquiditySnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.principal = principal;
        this.fxRate = fxRate;
        this.unit = unit;
        this.costCenter = costCenter;
        this.region = region;
        this.budget = budget;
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

    public int getValueDate() {
        return valueDate;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getRegion() {
        return region;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public LiquiditySnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(LiquiditySnapshotStatus status) {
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

    public boolean canMoveTo(LiquiditySnapshotStatus next) {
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
                return next == LiquiditySnapshotStatus.RESOLVED || next == LiquiditySnapshotStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == LiquiditySnapshotStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LiquiditySnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "liquidity snapshot", code);
    }

    public double weightedLoad() {
        return Math.round((principal - fxRate) * 100.0) / 100.0;
    }

    public LiquiditySnapshot copy() {
        return new LiquiditySnapshot(
                code,
                label,
                valueDate,
                principal,
                fxRate,
                unit,
                costCenter,
                region,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
