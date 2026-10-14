package com.acme.finance.taxops.filing.audit;

import java.util.Map;

public record LabelFilingAgreementAdjuster(Map<String, Double> factors) implements FilingAgreementModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FilingAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
