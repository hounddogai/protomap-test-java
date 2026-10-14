package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.text.Text;

/** The record of a manual exposure policy and its current status. */
public final class ManualExposurePolicy {
    private final String code;
    private final String name;
    private final int windowDays;
    private final String invoiceRef;
    private final String title;
    private final int quantity;
    private final String segment;
    private final double budget;
    private final String currency;
    private final double floorValue;
    private ManualExposurePolicyStatus status;

    public ManualExposurePolicy(
            String code,
            String name,
            int windowDays,
            String invoiceRef,
            String title,
            int quantity,
            String segment,
            double budget,
            String currency,
            double floorValue,
            ManualExposurePolicyStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.invoiceRef = invoiceRef;
        this.title = title;
        this.quantity = quantity;
        this.segment = segment;
        this.budget = budget;
        this.currency = currency;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSegment() {
        return segment;
    }

    public double getBudget() {
        return budget;
    }

    public String getCurrency() {
        return currency;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ManualExposurePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ManualExposurePolicyStatus status) {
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

    public boolean canMoveTo(ManualExposurePolicyStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ManualExposurePolicyStatus.SCHEDULED || next == ManualExposurePolicyStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualExposurePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual exposure policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual exposure policy", code);
    }

    public double adjustedExposure() {
        return Math.round((floorValue - (double) windowDays) * 100.0) / 100.0;
    }

    public ManualExposurePolicy copy() {
        return new ManualExposurePolicy(
                code,
                name,
                windowDays,
                invoiceRef,
                title,
                quantity,
                segment,
                budget,
                currency,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
