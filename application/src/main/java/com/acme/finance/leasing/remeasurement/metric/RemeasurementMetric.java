package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.text.Text;

/** A remeasurement metric as the remeasurement team keeps it. */
public final class RemeasurementMetric {
    private final String code;
    private final String name;
    private final boolean approved;
    private final String invoiceRef;
    private final double discount;
    private final int priority;
    private final String country;
    private final int graceDays;
    private RemeasurementMetricStatus status;

    public RemeasurementMetric(
            String code,
            String name,
            boolean approved,
            String invoiceRef,
            double discount,
            int priority,
            String country,
            int graceDays,
            RemeasurementMetricStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.invoiceRef = invoiceRef;
        this.discount = discount;
        this.priority = priority;
        this.country = country;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getDiscount() {
        return discount;
    }

    public int getPriority() {
        return priority;
    }

    public String getCountry() {
        return country;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public RemeasurementMetricStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementMetricStatus status) {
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

    public boolean canMoveTo(RemeasurementMetricStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RemeasurementMetricStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RemeasurementMetricStatus.REOPENED || next == RemeasurementMetricStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "remeasurement metric", code);
    }

    public double projectedValue() {
        return Math.round((discount - (double) priority) * 100.0) / 100.0;
    }

    public RemeasurementMetric copy() {
        return new RemeasurementMetric(
                code,
                name,
                approved,
                invoiceRef,
                discount,
                priority,
                country,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
