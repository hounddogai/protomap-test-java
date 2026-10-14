package com.acme.finance.regreport.filing.variance;

import java.util.Map;

public record LabelFilingRequestAdjuster(Map<String, Double> factors) implements FilingRequestModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FilingRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
