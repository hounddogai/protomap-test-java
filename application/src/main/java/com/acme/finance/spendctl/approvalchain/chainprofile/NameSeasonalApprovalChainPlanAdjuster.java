package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.Map;

public record NameSeasonalApprovalChainPlanAdjuster(
        Map<String, Double> factors) implements SeasonalApprovalChainPlanAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(SeasonalApprovalChainPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
