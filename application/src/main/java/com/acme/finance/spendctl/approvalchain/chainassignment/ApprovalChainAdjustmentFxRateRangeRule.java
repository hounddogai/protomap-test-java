package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainAdjustmentFxRateRangeRule(double min, double max) implements ApprovalChainAdjustmentRule {
    @Override
    public List<String> check(ApprovalChainAdjustment item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
