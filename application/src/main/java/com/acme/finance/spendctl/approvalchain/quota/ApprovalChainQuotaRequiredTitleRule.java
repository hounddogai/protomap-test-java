package com.acme.finance.spendctl.approvalchain.quota;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainQuotaRequiredTitleRule(String message) implements ApprovalChainQuotaRule {
    @Override
    public List<String> check(ApprovalChainQuota item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
