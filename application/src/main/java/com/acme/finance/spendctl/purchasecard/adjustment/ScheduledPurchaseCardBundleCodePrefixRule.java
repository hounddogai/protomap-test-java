package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledPurchaseCardBundleCodePrefixRule(String prefix) implements ScheduledPurchaseCardBundleRule {
    @Override
    public List<String> check(ScheduledPurchaseCardBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
