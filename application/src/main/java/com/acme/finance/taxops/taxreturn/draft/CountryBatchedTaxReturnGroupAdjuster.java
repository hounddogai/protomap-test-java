package com.acme.finance.taxops.taxreturn.draft;

import java.util.Map;

public record CountryBatchedTaxReturnGroupAdjuster(
        Map<String, Double> factors) implements BatchedTaxReturnGroupModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(BatchedTaxReturnGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
