package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.ArrayList;
import java.util.List;

public record StrictApprovalChainQuotaOwnerIdLengthRule(int maxLength) implements StrictApprovalChainQuotaRule {
    @Override
    public List<String> check(StrictApprovalChainQuota item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
