package com.acme.finance.investor.nav.draft;

import java.util.Map;

public record CountryScheduledNavQuotaAdjuster(Map<String, Double> factors) implements ScheduledNavQuotaFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ScheduledNavQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
