package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitQuotaReviewerLengthRule(int maxLength) implements SpendLimitQuotaRule {
    @Override
    public List<String> check(SpendLimitQuota item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
