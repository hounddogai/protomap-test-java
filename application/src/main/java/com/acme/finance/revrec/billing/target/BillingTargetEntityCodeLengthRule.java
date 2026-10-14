package com.acme.finance.revrec.billing.target;

import java.util.ArrayList;
import java.util.List;

public record BillingTargetEntityCodeLengthRule(int maxLength) implements BillingTargetRule {
    @Override
    public List<String> check(BillingTarget item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
