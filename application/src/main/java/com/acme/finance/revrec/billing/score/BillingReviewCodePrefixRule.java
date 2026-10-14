package com.acme.finance.revrec.billing.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BillingReviewCodePrefixRule(String prefix) implements BillingReviewRule {
    @Override
    public List<String> check(BillingReview item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
