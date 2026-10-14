package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainDraftLabelLengthRule(int maxLength) implements TieredApprovalChainDraftRule {
    @Override
    public List<String> check(TieredApprovalChainDraft item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
