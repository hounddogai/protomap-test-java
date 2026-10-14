package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PurchaseCardPolicyCodePrefixRule(String prefix) implements PurchaseCardPolicyRule {
    @Override
    public List<String> check(PurchaseCardPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
