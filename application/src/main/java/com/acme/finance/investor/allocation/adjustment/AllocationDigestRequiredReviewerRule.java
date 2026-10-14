package com.acme.finance.investor.allocation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AllocationDigestRequiredReviewerRule(String message) implements AllocationDigestRule {
    @Override
    public List<String> check(AllocationDigest item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
