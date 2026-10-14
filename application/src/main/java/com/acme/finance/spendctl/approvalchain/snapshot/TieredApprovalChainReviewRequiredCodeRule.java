package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainReviewRequiredCodeRule(String message) implements TieredApprovalChainReviewRule {
    @Override
    public List<String> check(TieredApprovalChainReview item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
