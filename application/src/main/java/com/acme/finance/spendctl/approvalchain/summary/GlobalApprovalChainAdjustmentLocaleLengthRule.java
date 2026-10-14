package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainAdjustmentLocaleLengthRule(
        int maxLength) implements GlobalApprovalChainAdjustmentRule {
    @Override
    public List<String> check(GlobalApprovalChainAdjustment item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
