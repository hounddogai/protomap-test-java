package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;

public record BatchedApprovalChainOverrideCodeLengthRule(int maxLength) implements BatchedApprovalChainOverrideRule {
    @Override
    public List<String> check(BatchedApprovalChainOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
