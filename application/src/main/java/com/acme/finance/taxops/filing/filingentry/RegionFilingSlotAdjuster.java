package com.acme.finance.taxops.filing.filingentry;

import java.util.Map;

public record RegionFilingSlotAdjuster(Map<String, Double> factors) implements FilingSlotFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(FilingSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
