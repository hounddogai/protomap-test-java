package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainBundleCodeLengthRule(int maxLength) implements ApprovalChainBundleRule {
    @Override
    public List<String> check(ApprovalChainBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
