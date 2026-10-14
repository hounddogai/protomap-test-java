package com.acme.finance.taxops.taxreturn.window;

import java.util.Map;

public record RegionLegacyTaxReturnRecordAdjuster(Map<String, Double> factors) implements LegacyTaxReturnRecordFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(LegacyTaxReturnRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
