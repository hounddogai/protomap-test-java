package com.acme.finance.regreport.filing.baseline;

import java.util.Map;

public record NameCappedFilingBaselineAdjuster(Map<String, Double> factors) implements CappedFilingBaselineModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CappedFilingBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
