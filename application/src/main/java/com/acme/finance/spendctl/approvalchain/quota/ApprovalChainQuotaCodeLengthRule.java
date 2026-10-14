package com.acme.finance.spendctl.approvalchain.quota;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainQuotaCodeLengthRule(int maxLength) implements ApprovalChainQuotaRule {
    @Override
    public List<String> check(ApprovalChainQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
