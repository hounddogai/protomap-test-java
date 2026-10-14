package com.acme.finance.taxops.withholding.milestone;

import java.util.Map;

public record LabelStrictWithholdingSlotAdjuster(Map<String, Double> factors) implements StrictWithholdingSlotFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(StrictWithholdingSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
