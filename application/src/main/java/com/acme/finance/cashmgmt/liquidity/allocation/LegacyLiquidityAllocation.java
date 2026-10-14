package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.text.Text;

/** One legacy liquidity allocation, with what the planners need to act on it. */
public final class LegacyLiquidityAllocation {
    private final String code;
    private final String title;
    private final double margin;
    private final double cost;
    private final double interestRate;
    private final double taxRate;
    private final String contactEmail;
    private final double floorValue;
    private int updatedAt;
    private LegacyLiquidityAllocationStatus status;

    public LegacyLiquidityAllocation(
            String code,
            String title,
            double margin,
            double cost,
            double interestRate,
            double taxRate,
            String contactEmail,
            double floorValue,
            int updatedAt,
            LegacyLiquidityAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.cost = cost;
        this.interestRate = interestRate;
        this.taxRate = taxRate;
        this.contactEmail = contactEmail;
        this.floorValue = floorValue;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public double getCost() {
        return cost;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LegacyLiquidityAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyLiquidityAllocationStatus status) {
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

    public boolean canMoveTo(LegacyLiquidityAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LegacyLiquidityAllocationStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == LegacyLiquidityAllocationStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == LegacyLiquidityAllocationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyLiquidityAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy liquidity allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedValue() {
        return Math.round((taxRate + (double) updatedAt) * 100.0) / 100.0;
    }

    public LegacyLiquidityAllocation copy() {
        return new LegacyLiquidityAllocation(
                code,
                title,
                margin,
                cost,
                interestRate,
                taxRate,
                contactEmail,
                floorValue,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
