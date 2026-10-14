package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainDraftCodeLengthRule(int maxLength) implements ApprovalChainDraftRule {
    @Override
    public List<String> check(ApprovalChainDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
