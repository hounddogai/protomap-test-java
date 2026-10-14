package com.acme.finance.spendctl.approvalchain.profile;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainThresholdCodeLengthRule(int maxLength) implements ApprovalChainThresholdRule {
    @Override
    public List<String> check(ApprovalChainThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
