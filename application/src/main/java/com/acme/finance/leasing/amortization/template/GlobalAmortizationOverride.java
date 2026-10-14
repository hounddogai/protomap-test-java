package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.text.Text;

/** The record of a global amortization override and its current status. */
public final class GlobalAmortizationOverride {
    private final String code;
    private final String title;
    private final double taxRate;
    private final double weight;
    private final int graceDays;
    private GlobalAmortizationOverrideStatus status;

    public GlobalAmortizationOverride(
            String code,
            String title,
            double taxRate,
            double weight,
            int graceDays,
            GlobalAmortizationOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.weight = weight;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getWeight() {
        return weight;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public GlobalAmortizationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalAmortizationOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalAmortizationOverrideStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalAmortizationOverrideStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == GlobalAmortizationOverrideStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(GlobalAmortizationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global amortization override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netTotal() {
        return Math.round((weight - taxRate) * 100.0) / 100.0;
    }

    public GlobalAmortizationOverride copy() {
        return new GlobalAmortizationOverride(code, title, taxRate, weight, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
