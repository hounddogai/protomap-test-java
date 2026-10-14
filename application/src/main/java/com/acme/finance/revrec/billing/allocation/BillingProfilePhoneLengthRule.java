package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.List;

public record BillingProfilePhoneLengthRule(int maxLength) implements BillingProfileRule {
    @Override
    public List<String> check(BillingProfile item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
