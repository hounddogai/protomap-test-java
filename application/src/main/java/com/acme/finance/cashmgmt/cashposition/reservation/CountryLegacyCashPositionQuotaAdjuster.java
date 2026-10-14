package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.Map;

public record CountryLegacyCashPositionQuotaAdjuster(
        Map<String, Double> factors) implements LegacyCashPositionQuotaAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(LegacyCashPositionQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
