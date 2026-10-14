package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainTargetNameLengthRule(int maxLength) implements ApprovalChainTargetRule {
    @Override
    public List<String> check(ApprovalChainTarget item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
