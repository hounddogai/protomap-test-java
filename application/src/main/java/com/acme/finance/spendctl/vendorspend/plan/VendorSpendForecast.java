package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.text.Text;

/** A vendor spend forecast as the vendor spend team keeps it. */
public final class VendorSpendForecast {
    private final String code;
    private final String title;
    private final double budget;
    private final String segment;
    private final String phone;
    private final String externalRef;
    private VendorSpendForecastStatus status;

    public VendorSpendForecast(
            String code,
            String title,
            double budget,
            String segment,
            String phone,
            String externalRef,
            VendorSpendForecastStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.segment = segment;
        this.phone = phone;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public String getSegment() {
        return segment;
    }

    public String getPhone() {
        return phone;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public VendorSpendForecastStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendForecastStatus status) {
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

    public boolean canMoveTo(VendorSpendForecastStatus next) {
        switch (status) {
            case NEW -> {
                return next == VendorSpendForecastStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == VendorSpendForecastStatus.DONE || next == VendorSpendForecastStatus.FAILED;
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

    public void moveTo(VendorSpendForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return budget;
    }

    public VendorSpendForecast copy() {
        return new VendorSpendForecast(code, title, budget, segment, phone, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
