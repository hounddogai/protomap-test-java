package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.List;

public record TieredFallbackCashPositionQuotaAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackCashPositionQuotaStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackCashPositionQuota item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
