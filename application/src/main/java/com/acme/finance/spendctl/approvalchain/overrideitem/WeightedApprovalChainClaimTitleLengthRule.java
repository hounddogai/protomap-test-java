package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record WeightedApprovalChainClaimTitleLengthRule(int maxLength) implements WeightedApprovalChainClaimRule {
    @Override
    public List<String> check(WeightedApprovalChainClaim item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
