package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.text.Text;

/** A exposure threshold as the exposure team keeps it. */
public final class ExposureThreshold {
    private String code;
    private final String label;
    private final String invoiceRef;
    private String reviewer;
    private final String country;
    private final double budget;
    private final String region;
    private int expiresAt;
    private int capacity;
    private final double discount;
    private final double cost;
    private ExposureThresholdStatus status;

    public ExposureThreshold(
            String code,
            String label,
            String invoiceRef,
            String reviewer,
            String country,
            double budget,
            String region,
            int expiresAt,
            int capacity,
            double discount,
            double cost,
            ExposureThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.reviewer = reviewer;
        this.country = country;
        this.budget = budget;
        this.region = region;
        this.expiresAt = expiresAt;
        this.capacity = capacity;
        this.discount = discount;
        this.cost = cost;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getCountry() {
        return country;
    }

    public double getBudget() {
        return budget;
    }

    public String getRegion() {
        return region;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getDiscount() {
        return discount;
    }

    public double getCost() {
        return cost;
    }

    public ExposureThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ExposureThresholdStatus.SCHEDULED || next == ExposureThresholdStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == ExposureThresholdStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ExposureThresholdStatus.COMPLETED || next == ExposureThresholdStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ExposureThresholdStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ExposureThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedValue() {
        return Math.round(cost * (double) capacity * 100.0) / 100.0;
    }

    public ExposureThreshold copy() {
        return new ExposureThreshold(
                code,
                label,
                invoiceRef,
                reviewer,
                country,
                budget,
                region,
                expiresAt,
                capacity,
                discount,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
