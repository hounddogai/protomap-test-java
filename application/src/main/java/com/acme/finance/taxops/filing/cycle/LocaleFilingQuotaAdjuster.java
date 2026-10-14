package com.acme.finance.taxops.filing.cycle;

import java.util.Map;

public record LocaleFilingQuotaAdjuster(Map<String, Double> factors) implements FilingQuotaFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(FilingQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
