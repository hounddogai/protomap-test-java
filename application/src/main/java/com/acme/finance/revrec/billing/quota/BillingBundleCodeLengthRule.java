package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public record BillingBundleCodeLengthRule(int maxLength) implements BillingBundleRule {
    @Override
    public List<String> check(BillingBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
