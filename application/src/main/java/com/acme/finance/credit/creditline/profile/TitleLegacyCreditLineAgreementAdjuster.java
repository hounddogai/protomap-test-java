package com.acme.finance.credit.creditline.profile;

import java.util.Map;

public record TitleLegacyCreditLineAgreementAdjuster(
        Map<String, Double> factors) implements LegacyCreditLineAgreementStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LegacyCreditLineAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
