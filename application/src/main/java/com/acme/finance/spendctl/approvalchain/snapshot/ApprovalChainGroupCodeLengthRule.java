package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainGroupCodeLengthRule(int maxLength) implements ApprovalChainGroupRule {
    @Override
    public List<String> check(ApprovalChainGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
