package com.acme.finance.cashmgmt.cashposition.reservation;

public record MinimumLegacyCashPositionQuotaAdjuster(double minimum) implements LegacyCashPositionQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyCashPositionQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
