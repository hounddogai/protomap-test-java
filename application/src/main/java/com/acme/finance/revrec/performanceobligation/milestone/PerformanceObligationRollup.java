package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.text.Text;

/** A performance obligation rollup. Its code is unique within a tenant. */
public final class PerformanceObligationRollup {
    private String code;
    private final String title;
    private String unit;
    private String contactEmail;
    private final double amount;
    private final double weight;
    private final String fiscalPeriod;
    private final int bookingDate;
    private int capacity;
    private final double floorValue;
    private final String currency;
    private PerformanceObligationRollupStatus status;

    public PerformanceObligationRollup(
            String code,
            String title,
            String unit,
            String contactEmail,
            double amount,
            double weight,
            String fiscalPeriod,
            int bookingDate,
            int capacity,
            double floorValue,
            String currency,
            PerformanceObligationRollupStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.contactEmail = contactEmail;
        this.amount = amount;
        this.weight = weight;
        this.fiscalPeriod = fiscalPeriod;
        this.bookingDate = bookingDate;
        this.capacity = capacity;
        this.floorValue = floorValue;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getAmount() {
        return amount;
    }

    public double getWeight() {
        return weight;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCurrency() {
        return currency;
    }

    public PerformanceObligationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationRollupStatus status) {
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

    public boolean canMoveTo(PerformanceObligationRollupStatus next) {
        switch (status) {
            case NEW -> {
                return next == PerformanceObligationRollupStatus.QUEUED || next == PerformanceObligationRollupStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PerformanceObligationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "performance obligation rollup", code);
    }

    public double effectiveVolume() {
        return Math.round((weight - (double) bookingDate) * 100.0) / 100.0;
    }

    public PerformanceObligationRollup copy() {
        return new PerformanceObligationRollup(
                code,
                title,
                unit,
                contactEmail,
                amount,
                weight,
                fiscalPeriod,
                bookingDate,
                capacity,
                floorValue,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
