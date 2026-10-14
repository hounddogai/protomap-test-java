package com.acme.finance.regreport.filing.tier;

import java.util.Map;

public record TitleStrictFilingRequestAdjuster(Map<String, Double> factors) implements StrictFilingRequestAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(StrictFilingRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
