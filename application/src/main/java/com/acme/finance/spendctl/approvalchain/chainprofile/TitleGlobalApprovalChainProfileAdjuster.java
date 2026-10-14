package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.Map;

public record TitleGlobalApprovalChainProfileAdjuster(
        Map<String, Double> factors) implements GlobalApprovalChainProfileAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(GlobalApprovalChainProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
