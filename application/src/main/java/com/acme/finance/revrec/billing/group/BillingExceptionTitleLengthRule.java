package com.acme.finance.revrec.billing.group;

import java.util.ArrayList;
import java.util.List;

public record BillingExceptionTitleLengthRule(int maxLength) implements BillingExceptionRule {
    @Override
    public List<String> check(BillingException item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
