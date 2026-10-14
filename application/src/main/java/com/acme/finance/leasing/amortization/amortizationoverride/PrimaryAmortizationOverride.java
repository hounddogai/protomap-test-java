package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.text.Text;

/** The record of a primary amortization override and its current status. */
public final class PrimaryAmortizationOverride {
    private final String code;
    private final String title;
    private final double minimum;
    private final String currency;
    private final double budget;
    private final String unit;
    private final int retries;
    private final double approvalLimit;
    private final String category;
    private final double fxRate;
    private final String summary;
    private PrimaryAmortizationOverrideStatus status;

    public PrimaryAmortizationOverride(
            String code,
            String title,
            double minimum,
            String currency,
            double budget,
            String unit,
            int retries,
            double approvalLimit,
            String category,
            double fxRate,
            String summary,
            PrimaryAmortizationOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.currency = currency;
        this.budget = budget;
        this.unit = unit;
        this.retries = retries;
        this.approvalLimit = approvalLimit;
        this.category = category;
        this.fxRate = fxRate;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCurrency() {
        return currency;
    }

    public double getBudget() {
        return budget;
    }

    public String getUnit() {
        return unit;
    }

    public int getRetries() {
        return retries;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCategory() {
        return category;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getSummary() {
        return summary;
    }

    public PrimaryAmortizationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryAmortizationOverrideStatus status) {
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

    public boolean canMoveTo(PrimaryAmortizationOverrideStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PrimaryAmortizationOverrideStatus.WARMING || next == PrimaryAmortizationOverrideStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PrimaryAmortizationOverrideStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryAmortizationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary amortization override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "primary amortization override", code);
    }

    public double adjustedLoad() {
        return Math.round(budget * minimum * 100.0) / 100.0;
    }

    public PrimaryAmortizationOverride copy() {
        return new PrimaryAmortizationOverride(
                code,
                title,
                minimum,
                currency,
                budget,
                unit,
                retries,
                approvalLimit,
                category,
                fxRate,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
