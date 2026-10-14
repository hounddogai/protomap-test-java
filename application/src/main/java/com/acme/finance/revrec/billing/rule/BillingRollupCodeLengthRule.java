package com.acme.finance.revrec.billing.rule;

import java.util.ArrayList;
import java.util.List;

public record BillingRollupCodeLengthRule(int maxLength) implements BillingRollupRule {
    @Override
    public List<String> check(BillingRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
