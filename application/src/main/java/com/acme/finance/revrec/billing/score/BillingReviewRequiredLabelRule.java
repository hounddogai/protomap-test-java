package com.acme.finance.revrec.billing.score;

import java.util.ArrayList;
import java.util.List;

public record BillingReviewRequiredLabelRule(String message) implements BillingReviewRule {
    @Override
    public List<String> check(BillingReview item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
