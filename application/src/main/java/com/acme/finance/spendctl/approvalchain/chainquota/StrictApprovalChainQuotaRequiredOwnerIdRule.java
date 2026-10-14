package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record StrictApprovalChainQuotaRequiredOwnerIdRule(String message) implements StrictApprovalChainQuotaRule {
    @Override
    public List<String> check(StrictApprovalChainQuota item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
