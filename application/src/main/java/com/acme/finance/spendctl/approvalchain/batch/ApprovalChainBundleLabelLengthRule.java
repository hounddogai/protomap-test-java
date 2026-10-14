package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainBundleLabelLengthRule(int maxLength) implements ApprovalChainBundleRule {
    @Override
    public List<String> check(ApprovalChainBundle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
