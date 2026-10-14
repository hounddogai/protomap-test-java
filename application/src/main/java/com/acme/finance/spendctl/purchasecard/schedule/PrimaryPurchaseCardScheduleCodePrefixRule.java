package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryPurchaseCardScheduleCodePrefixRule(String prefix) implements PrimaryPurchaseCardScheduleRule {
    @Override
    public List<String> check(PrimaryPurchaseCardSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
