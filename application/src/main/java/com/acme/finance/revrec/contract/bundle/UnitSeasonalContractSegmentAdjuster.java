package com.acme.finance.revrec.contract.bundle;

import java.util.Map;

public record UnitSeasonalContractSegmentAdjuster(Map<String, Double> factors) implements SeasonalContractSegmentStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(SeasonalContractSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
