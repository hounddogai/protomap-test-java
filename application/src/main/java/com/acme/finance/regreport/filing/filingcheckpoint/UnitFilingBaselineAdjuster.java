package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.Map;

public record UnitFilingBaselineAdjuster(Map<String, Double> factors) implements FilingBaselineModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(FilingBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
