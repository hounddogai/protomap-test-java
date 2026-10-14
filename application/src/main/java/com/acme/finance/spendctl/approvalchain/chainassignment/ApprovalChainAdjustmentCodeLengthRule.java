package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainAdjustmentCodeLengthRule(int maxLength) implements ApprovalChainAdjustmentRule {
    @Override
    public List<String> check(ApprovalChainAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
