package com.acme.finance.revrec.billing.score;

import java.util.ArrayList;
import java.util.List;

public record BillingScoreContactEmailLengthRule(int maxLength) implements BillingScoreRule {
    @Override
    public List<String> check(BillingScore item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
