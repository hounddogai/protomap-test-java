package com.acme.finance.fpna.allocation.variance;

import java.util.Map;

public record TitleWeightedAllocationLedgerAdjuster(
        Map<String, Double> factors) implements WeightedAllocationLedgerFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedAllocationLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
