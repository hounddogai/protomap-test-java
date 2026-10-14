package com.acme.finance.revrec.billing.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BillingSlotCodePrefixRule(String prefix) implements BillingSlotRule {
    @Override
    public List<String> check(BillingSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
