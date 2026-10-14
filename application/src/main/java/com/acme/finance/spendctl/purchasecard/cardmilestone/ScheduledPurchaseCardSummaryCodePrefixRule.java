package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledPurchaseCardSummaryCodePrefixRule(String prefix) implements ScheduledPurchaseCardSummaryRule {
    @Override
    public List<String> check(ScheduledPurchaseCardSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
