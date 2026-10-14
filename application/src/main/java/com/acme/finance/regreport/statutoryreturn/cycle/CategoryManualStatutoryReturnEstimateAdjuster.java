package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.Map;

public record CategoryManualStatutoryReturnEstimateAdjuster(
        Map<String, Double> factors) implements ManualStatutoryReturnEstimateModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ManualStatutoryReturnEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
