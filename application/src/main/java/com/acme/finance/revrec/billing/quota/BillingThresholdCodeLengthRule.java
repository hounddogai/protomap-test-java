package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public record BillingThresholdCodeLengthRule(int maxLength) implements BillingThresholdRule {
    @Override
    public List<String> check(BillingThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
