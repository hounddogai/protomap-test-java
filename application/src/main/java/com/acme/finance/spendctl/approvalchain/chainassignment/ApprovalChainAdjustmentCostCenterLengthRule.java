package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainAdjustmentCostCenterLengthRule(int maxLength) implements ApprovalChainAdjustmentRule {
    @Override
    public List<String> check(ApprovalChainAdjustment item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
