package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.Map;

public record CountryDefaultApprovalChainProfileAdjuster(
        Map<String, Double> factors) implements DefaultApprovalChainProfileModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(DefaultApprovalChainProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
