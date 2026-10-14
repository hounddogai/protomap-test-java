package com.acme.finance.taxops.taxreturn.assignment;

import java.util.Map;

public record CategoryTaxReturnAgreementAdjuster(Map<String, Double> factors) implements TaxReturnAgreementModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(TaxReturnAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
