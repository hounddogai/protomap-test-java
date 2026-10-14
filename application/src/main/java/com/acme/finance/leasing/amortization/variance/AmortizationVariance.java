package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.text.Text;

/** The record of a amortization variance and its current status. */
public final class AmortizationVariance {
    private String code;
    private String name;
    private int windowDays;
    private String timezone;
    private final double budget;
    private AmortizationVarianceStatus status;

    public AmortizationVariance(
            String code,
            String name,
            int windowDays,
            String timezone,
            double budget,
            AmortizationVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.timezone = timezone;
        this.budget = budget;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getBudget() {
        return budget;
    }

    public AmortizationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationVarianceStatus status) {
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

    public boolean canMoveTo(AmortizationVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AmortizationVarianceStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == AmortizationVarianceStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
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

    public void moveTo(AmortizationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(((double) windowDays - budget) * 100.0) / 100.0;
    }

    public AmortizationVariance copy() {
        return new AmortizationVariance(code, name, windowDays, timezone, budget, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
