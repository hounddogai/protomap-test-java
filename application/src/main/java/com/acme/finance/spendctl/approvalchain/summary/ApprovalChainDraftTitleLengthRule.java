package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainDraftTitleLengthRule(int maxLength) implements ApprovalChainDraftRule {
    @Override
    public List<String> check(ApprovalChainDraft item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
