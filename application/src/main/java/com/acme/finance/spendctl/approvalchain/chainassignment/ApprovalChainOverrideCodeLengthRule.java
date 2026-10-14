package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainOverrideCodeLengthRule(int maxLength) implements ApprovalChainOverrideRule {
    @Override
    public List<String> check(ApprovalChainOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
