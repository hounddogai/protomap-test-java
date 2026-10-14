package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainDraftRequiredLabelRule(String message) implements TieredApprovalChainDraftRule {
    @Override
    public List<String> check(TieredApprovalChainDraft item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
