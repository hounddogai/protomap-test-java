package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PurchaseCardDraftCodePrefixRule(String prefix) implements PurchaseCardDraftRule {
    @Override
    public List<String> check(PurchaseCardDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
