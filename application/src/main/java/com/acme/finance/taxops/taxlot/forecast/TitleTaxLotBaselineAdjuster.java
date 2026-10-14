package com.acme.finance.taxops.taxlot.forecast;

import java.util.Map;

public record TitleTaxLotBaselineAdjuster(Map<String, Double> factors) implements TaxLotBaselineModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TaxLotBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
