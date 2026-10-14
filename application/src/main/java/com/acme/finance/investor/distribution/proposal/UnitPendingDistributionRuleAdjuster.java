package com.acme.finance.investor.distribution.proposal;

import java.util.Map;

public record UnitPendingDistributionRuleAdjuster(Map<String, Double> factors) implements PendingDistributionRuleStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(PendingDistributionRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
