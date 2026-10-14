package com.acme.finance.revrec.billing.target;

import java.util.ArrayList;
import java.util.List;

public record BillingTargetCodeLengthRule(int maxLength) implements BillingTargetRule {
    @Override
    public List<String> check(BillingTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
