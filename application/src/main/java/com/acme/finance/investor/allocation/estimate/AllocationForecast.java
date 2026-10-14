package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a allocation forecast and its current status. */
public final class AllocationForecast {
    private final String code;
    private String name;
    private final int capacity;
    private String country;
    private final double budget;
    private final double threshold;
    private int bookingDate;
    private final double approvalLimit;
    private AllocationForecastStatus status;

    public AllocationForecast(
            String code,
            String name,
            int capacity,
            String country,
            double budget,
            double threshold,
            int bookingDate,
            double approvalLimit,
            AllocationForecastStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.country = country;
        this.budget = budget;
        this.threshold = threshold;
        this.bookingDate = bookingDate;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getBudget() {
        return budget;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public AllocationForecastStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationForecastStatus status) {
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

    public boolean canMoveTo(AllocationForecastStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AllocationForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedValue() {
        return Math.round((threshold + (double) capacity) * 100.0) / 100.0;
    }

    public AllocationForecast copy() {
        return new AllocationForecast(
                code,
                name,
                capacity,
                country,
                budget,
                threshold,
                bookingDate,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
