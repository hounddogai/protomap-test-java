package com.acme.finance.spendctl.approvalchain.window;

import java.util.Map;

public record CountryApprovalChainWindowAdjuster(Map<String, Double> factors) implements ApprovalChainWindowFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ApprovalChainWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
