package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public record PrimarySpendLimitDigestReviewerLengthRule(int maxLength) implements PrimarySpendLimitDigestRule {
    @Override
    public List<String> check(PrimarySpendLimitDigest item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
