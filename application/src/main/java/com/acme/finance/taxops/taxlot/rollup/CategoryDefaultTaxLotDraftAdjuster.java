package com.acme.finance.taxops.taxlot.rollup;

import java.util.Map;

public record CategoryDefaultTaxLotDraftAdjuster(Map<String, Double> factors) implements DefaultTaxLotDraftModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(DefaultTaxLotDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
