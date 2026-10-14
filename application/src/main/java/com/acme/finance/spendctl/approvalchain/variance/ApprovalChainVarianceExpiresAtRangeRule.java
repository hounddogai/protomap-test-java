package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainVarianceExpiresAtRangeRule(int min, int max) implements ApprovalChainVarianceRule {
    @Override
    public List<String> check(ApprovalChainVariance item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
