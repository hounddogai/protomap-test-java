package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalApprovalChainTargetInvoiceRefLengthRule(
        int maxLength) implements SeasonalApprovalChainTargetRule {
    @Override
    public List<String> check(SeasonalApprovalChainTarget item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
