package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public record BillingEntryLabelLengthRule(int maxLength) implements BillingEntryRule {
    @Override
    public List<String> check(BillingEntry item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
