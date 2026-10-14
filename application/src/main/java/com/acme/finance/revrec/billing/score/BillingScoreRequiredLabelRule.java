package com.acme.finance.revrec.billing.score;

import java.util.ArrayList;
import java.util.List;

public record BillingScoreRequiredLabelRule(String message) implements BillingScoreRule {
    @Override
    public List<String> check(BillingScore item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
