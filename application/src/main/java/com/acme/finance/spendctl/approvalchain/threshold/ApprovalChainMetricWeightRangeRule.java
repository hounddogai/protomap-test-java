package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainMetricWeightRangeRule(double min, double max) implements ApprovalChainMetricRule {
    @Override
    public List<String> check(ApprovalChainMetric item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
