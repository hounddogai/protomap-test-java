package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainTierInvoiceRefLengthRule(int maxLength) implements ApprovalChainTierRule {
    @Override
    public List<String> check(ApprovalChainTier item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
