package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainAdjustmentAmountRangeRule(
        double min,
        double max) implements GlobalApprovalChainAdjustmentRule {
    @Override
    public List<String> check(GlobalApprovalChainAdjustment item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
