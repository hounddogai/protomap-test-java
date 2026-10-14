package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.text.Text;

/** A liquidity adjustment. Its code is unique within a tenant. */
public final class LiquidityAdjustment {
    private final String code;
    private final String label;
    private final double taxRate;
    private final String title;
    private final boolean approved;
    private final double principal;
    private final String description;
    private final double floorValue;
    private final int bookingDate;
    private final int retries;
    private LiquidityAdjustmentStatus status;

    public LiquidityAdjustment(
            String code,
            String label,
            double taxRate,
            String title,
            boolean approved,
            double principal,
            String description,
            double floorValue,
            int bookingDate,
            int retries,
            LiquidityAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.title = title;
        this.approved = approved;
        this.principal = principal;
        this.description = description;
        this.floorValue = floorValue;
        this.bookingDate = bookingDate;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getTitle() {
        return title;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getDescription() {
        return description;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getRetries() {
        return retries;
    }

    public LiquidityAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityAdjustmentStatus status) {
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

    public boolean canMoveTo(LiquidityAdjustmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == LiquidityAdjustmentStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedExposure() {
        return Math.round(floorValue * (double) retries * 100.0) / 100.0;
    }

    public LiquidityAdjustment copy() {
        return new LiquidityAdjustment(
                code,
                label,
                taxRate,
                title,
                approved,
                principal,
                description,
                floorValue,
                bookingDate,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
