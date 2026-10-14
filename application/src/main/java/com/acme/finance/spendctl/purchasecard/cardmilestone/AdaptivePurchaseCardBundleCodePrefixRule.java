package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptivePurchaseCardBundleCodePrefixRule(String prefix) implements AdaptivePurchaseCardBundleRule {
    @Override
    public List<String> check(AdaptivePurchaseCardBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
