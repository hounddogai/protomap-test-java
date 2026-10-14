package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainDraftRequiredContactEmailRule(String message) implements ApprovalChainDraftRule {
    @Override
    public List<String> check(ApprovalChainDraft item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
