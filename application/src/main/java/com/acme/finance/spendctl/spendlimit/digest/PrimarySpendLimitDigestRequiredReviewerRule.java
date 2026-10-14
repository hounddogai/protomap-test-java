package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public record PrimarySpendLimitDigestRequiredReviewerRule(String message) implements PrimarySpendLimitDigestRule {
    @Override
    public List<String> check(PrimarySpendLimitDigest item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
