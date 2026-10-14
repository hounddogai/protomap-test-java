package com.acme.finance.taxops.taxreturn.metric;

import java.util.Map;

public record LabelTaxReturnRecordAdjuster(Map<String, Double> factors) implements TaxReturnRecordFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TaxReturnRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
