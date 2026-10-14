package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainEstimateTitleLengthRule(int maxLength) implements TieredApprovalChainEstimateRule {
    @Override
    public List<String> check(TieredApprovalChainEstimate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
