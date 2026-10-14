package com.acme.finance.taxops.filing.request;

import java.util.Map;

public record LocaleFilingRequestAdjuster(Map<String, Double> factors) implements FilingRequestFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(FilingRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
