package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.Map;

public record TitlePendingTaxReturnTemplateAdjuster(
        Map<String, Double> factors) implements PendingTaxReturnTemplateModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingTaxReturnTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
