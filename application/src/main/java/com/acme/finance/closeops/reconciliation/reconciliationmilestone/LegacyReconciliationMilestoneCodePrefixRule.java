package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyReconciliationMilestoneCodePrefixRule(String prefix) implements LegacyReconciliationMilestoneRule {
    @Override
    public List<String> check(LegacyReconciliationMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
