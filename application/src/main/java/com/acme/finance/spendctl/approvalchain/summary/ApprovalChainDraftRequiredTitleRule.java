package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainDraftRequiredTitleRule(String message) implements ApprovalChainDraftRule {
    @Override
    public List<String> check(ApprovalChainDraft item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
