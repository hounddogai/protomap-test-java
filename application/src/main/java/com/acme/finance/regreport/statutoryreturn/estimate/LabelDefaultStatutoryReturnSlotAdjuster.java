package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.Map;

public record LabelDefaultStatutoryReturnSlotAdjuster(
        Map<String, Double> factors) implements DefaultStatutoryReturnSlotFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DefaultStatutoryReturnSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
