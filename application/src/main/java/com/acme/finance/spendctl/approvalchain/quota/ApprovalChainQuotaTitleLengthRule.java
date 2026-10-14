package com.acme.finance.spendctl.approvalchain.quota;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainQuotaTitleLengthRule(int maxLength) implements ApprovalChainQuotaRule {
    @Override
    public List<String> check(ApprovalChainQuota item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
