package com.acme.finance.taxops.taxreturn.template;

import java.util.Map;

public record TitleTaxReturnTemplateAdjuster(Map<String, Double> factors) implements TaxReturnTemplateModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TaxReturnTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
