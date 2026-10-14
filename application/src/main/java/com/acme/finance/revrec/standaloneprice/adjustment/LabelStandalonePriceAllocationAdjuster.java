package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.Map;

public record LabelStandalonePriceAllocationAdjuster(
        Map<String, Double> factors) implements StandalonePriceAllocationStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(StandalonePriceAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
