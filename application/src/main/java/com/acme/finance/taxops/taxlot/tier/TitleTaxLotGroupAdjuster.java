package com.acme.finance.taxops.taxlot.tier;

import java.util.Map;

public record TitleTaxLotGroupAdjuster(Map<String, Double> factors) implements TaxLotGroupFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TaxLotGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
