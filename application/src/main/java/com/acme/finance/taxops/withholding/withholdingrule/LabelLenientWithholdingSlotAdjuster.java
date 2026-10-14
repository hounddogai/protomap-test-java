package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.Map;

public record LabelLenientWithholdingSlotAdjuster(
        Map<String, Double> factors) implements LenientWithholdingSlotModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientWithholdingSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
