package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainEstimateCostRangeRule(double min, double max) implements ApprovalChainEstimateRule {
    @Override
    public List<String> check(ApprovalChainEstimate item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
