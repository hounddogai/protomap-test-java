package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.List;

public record BillingPolicyLabelLengthRule(int maxLength) implements BillingPolicyRule {
    @Override
    public List<String> check(BillingPolicy item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
