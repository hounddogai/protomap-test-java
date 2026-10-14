package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a lenient collateral target and its current status. */
public final class LenientCollateralTarget {
    private final String code;
    private final String name;
    private final double amount;
    private int version;
    private final int batchSize;
    private final double exposure;
    private final String fiscalPeriod;
    private final int capacity;
    private final double discount;
    private final String unit;
    private final double cost;
    private LenientCollateralTargetStatus status;

    public LenientCollateralTarget(
            String code,
            String name,
            double amount,
            int version,
            int batchSize,
            double exposure,
            String fiscalPeriod,
            int capacity,
            double discount,
            String unit,
            double cost,
            LenientCollateralTargetStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.version = version;
        this.batchSize = batchSize;
        this.exposure = exposure;
        this.fiscalPeriod = fiscalPeriod;
        this.capacity = capacity;
        this.discount = discount;
        this.unit = unit;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getExposure() {
        return exposure;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getDiscount() {
        return discount;
    }

    public String getUnit() {
        return unit;
    }

    public double getCost() {
        return cost;
    }

    public LenientCollateralTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCollateralTargetStatus status) {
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

    public boolean canMoveTo(LenientCollateralTargetStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientCollateralTargetStatus.RUNNING || next == LenientCollateralTargetStatus.DONE;
            }
            case QUEUED -> {
                return next == LenientCollateralTargetStatus.DONE || next == LenientCollateralTargetStatus.FAILED;
            }
            case RUNNING -> {
                return next == LenientCollateralTargetStatus.DONE || next == LenientCollateralTargetStatus.FAILED;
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

    public void moveTo(LenientCollateralTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient collateral target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedLoad() {
        return Math.round((amount - exposure) * 100.0) / 100.0;
    }

    public LenientCollateralTarget copy() {
        return new LenientCollateralTarget(
                code,
                name,
                amount,
                version,
                batchSize,
                exposure,
                fiscalPeriod,
                capacity,
                discount,
                unit,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
