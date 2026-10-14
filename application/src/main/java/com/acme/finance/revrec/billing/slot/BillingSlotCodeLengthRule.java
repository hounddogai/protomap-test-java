package com.acme.finance.revrec.billing.slot;

import java.util.ArrayList;
import java.util.List;

public record BillingSlotCodeLengthRule(int maxLength) implements BillingSlotRule {
    @Override
    public List<String> check(BillingSlot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
