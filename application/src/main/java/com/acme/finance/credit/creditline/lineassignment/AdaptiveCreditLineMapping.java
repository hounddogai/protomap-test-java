package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.text.Text;

/** A adaptive credit line mapping as the credit line team keeps it. */
public final class AdaptiveCreditLineMapping {
    private String code;
    private final String name;
    private final int bookingDate;
    private final double minimum;
    private final String unit;
    private final int attempts;
    private final double discount;
    private final double cost;
    private final String externalRef;
    private final String counterparty;
    private AdaptiveCreditLineMappingStatus status;

    public AdaptiveCreditLineMapping(
            String code,
            String name,
            int bookingDate,
            double minimum,
            String unit,
            int attempts,
            double discount,
            double cost,
            String externalRef,
            String counterparty,
            AdaptiveCreditLineMappingStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.minimum = minimum;
        this.unit = unit;
        this.attempts = attempts;
        this.discount = discount;
        this.cost = cost;
        this.externalRef = externalRef;
        this.counterparty = counterparty;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getUnit() {
        return unit;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getDiscount() {
        return discount;
    }

    public double getCost() {
        return cost;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public AdaptiveCreditLineMappingStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCreditLineMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveCreditLineMappingStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AdaptiveCreditLineMappingStatus.WARMING || next == AdaptiveCreditLineMappingStatus.DRAINING;
            }
            case WARMING -> {
                return next == AdaptiveCreditLineMappingStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == AdaptiveCreditLineMappingStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveCreditLineMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive credit line mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedExposure() {
        return Math.round(cost * discount * 100.0) / 100.0;
    }

    public AdaptiveCreditLineMapping copy() {
        return new AdaptiveCreditLineMapping(
                code,
                name,
                bookingDate,
                minimum,
                unit,
                attempts,
                discount,
                cost,
                externalRef,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
