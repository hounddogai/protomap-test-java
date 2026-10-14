package com.acme.finance.investor.distribution.policy;

import java.util.Map;

public record LabelDistributionAgreementAdjuster(Map<String, Double> factors) implements DistributionAgreementModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DistributionAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
