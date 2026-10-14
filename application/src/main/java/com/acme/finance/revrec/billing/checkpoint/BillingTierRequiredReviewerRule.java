package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record BillingTierRequiredReviewerRule(String message) implements BillingTierRule {
    @Override
    public List<String> check(BillingTier item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
