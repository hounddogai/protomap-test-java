package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.Map;

public record TitleApprovalChainForecastAdjuster(Map<String, Double> factors) implements ApprovalChainForecastModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ApprovalChainForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
