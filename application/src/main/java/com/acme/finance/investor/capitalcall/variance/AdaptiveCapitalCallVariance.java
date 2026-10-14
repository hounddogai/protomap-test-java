package com.acme.finance.investor.capitalcall.variance;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive capital call variance and its current status. */
public final class AdaptiveCapitalCallVariance {
    private final String code;
    private final String label;
    private final int retries;
    private final double taxRate;
    private final String unit;
    private final double principal;
    private final String currency;
    private final int attempts;
    private final int quantity;
    private final String externalRef;
    private int startsAt;
    private AdaptiveCapitalCallVarianceStatus status;

    public AdaptiveCapitalCallVariance(
            String code,
            String label,
            int retries,
            double taxRate,
            String unit,
            double principal,
            String currency,
            int attempts,
            int quantity,
            String externalRef,
            int startsAt,
            AdaptiveCapitalCallVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.taxRate = taxRate;
        this.unit = unit;
        this.principal = principal;
        this.currency = currency;
        this.attempts = attempts;
        this.quantity = quantity;
        this.externalRef = externalRef;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getUnit() {
        return unit;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCurrency() {
        return currency;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public AdaptiveCapitalCallVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCapitalCallVarianceStatus status) {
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

    public boolean canMoveTo(AdaptiveCapitalCallVarianceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == AdaptiveCapitalCallVarianceStatus.PUBLISHED;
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

    public void moveTo(AdaptiveCapitalCallVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive capital call variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "adaptive capital call variance", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) quantity + (double) attempts) * 100.0) / 100.0;
    }

    public AdaptiveCapitalCallVariance copy() {
        return new AdaptiveCapitalCallVariance(
                code,
                label,
                retries,
                taxRate,
                unit,
                principal,
                currency,
                attempts,
                quantity,
                externalRef,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
