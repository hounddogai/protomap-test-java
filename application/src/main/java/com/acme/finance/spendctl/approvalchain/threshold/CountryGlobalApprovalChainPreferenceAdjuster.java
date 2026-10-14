package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.Map;

public record CountryGlobalApprovalChainPreferenceAdjuster(
        Map<String, Double> factors) implements GlobalApprovalChainPreferenceFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(GlobalApprovalChainPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
