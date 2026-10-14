package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.text.Text;

/** One legacy capital call variance, with what the planners need to act on it. */
public final class LegacyCapitalCallVariance {
    private final String code;
    private String label;
    private final int attempts;
    private final double discount;
    private final double minimum;
    private String unit;
    private final double fxRate;
    private String counterparty;
    private final int quantity;
    private final double rate;
    private LegacyCapitalCallVarianceStatus status;

    public LegacyCapitalCallVariance(
            String code,
            String label,
            int attempts,
            double discount,
            double minimum,
            String unit,
            double fxRate,
            String counterparty,
            int quantity,
            double rate,
            LegacyCapitalCallVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.discount = discount;
        this.minimum = minimum;
        this.unit = unit;
        this.fxRate = fxRate;
        this.counterparty = counterparty;
        this.quantity = quantity;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getDiscount() {
        return discount;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getRate() {
        return rate;
    }

    public LegacyCapitalCallVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCapitalCallVarianceStatus status) {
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

    public boolean canMoveTo(LegacyCapitalCallVarianceStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LegacyCapitalCallVarianceStatus.PUBLISHED || next == LegacyCapitalCallVarianceStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == LegacyCapitalCallVarianceStatus.PUBLISHED || next == LegacyCapitalCallVarianceStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == LegacyCapitalCallVarianceStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyCapitalCallVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy capital call variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedTotal() {
        return Math.round(rate * minimum * 100.0) / 100.0;
    }

    public LegacyCapitalCallVariance copy() {
        return new LegacyCapitalCallVariance(
                code,
                label,
                attempts,
                discount,
                minimum,
                unit,
                fxRate,
                counterparty,
                quantity,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
