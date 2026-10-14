package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainEstimateTitleLengthRule(int maxLength) implements ApprovalChainEstimateRule {
    @Override
    public List<String> check(ApprovalChainEstimate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
