package com.acme.finance.fpna.variance.preference;

import java.util.Map;

public record UnitRegionalVarianceSlotAdjuster(Map<String, Double> factors) implements RegionalVarianceSlotModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(RegionalVarianceSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
