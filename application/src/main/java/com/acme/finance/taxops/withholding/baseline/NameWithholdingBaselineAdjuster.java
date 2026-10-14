package com.acme.finance.taxops.withholding.baseline;

import java.util.Map;

public record NameWithholdingBaselineAdjuster(Map<String, Double> factors) implements WithholdingBaselineFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(WithholdingBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
