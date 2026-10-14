package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainAdjustmentExternalRefLengthRule(int maxLength) implements ApprovalChainAdjustmentRule {
    @Override
    public List<String> check(ApprovalChainAdjustment item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
