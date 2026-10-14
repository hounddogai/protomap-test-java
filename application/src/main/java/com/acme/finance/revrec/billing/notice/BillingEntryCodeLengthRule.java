package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public record BillingEntryCodeLengthRule(int maxLength) implements BillingEntryRule {
    @Override
    public List<String> check(BillingEntry item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
