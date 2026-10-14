package com.acme.finance.cashmgmt.cashposition.reservation;

public record PercentLegacyCashPositionQuotaAdjuster(double percent) implements LegacyCashPositionQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyCashPositionQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
