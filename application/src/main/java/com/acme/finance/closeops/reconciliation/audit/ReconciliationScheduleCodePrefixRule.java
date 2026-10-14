package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReconciliationScheduleCodePrefixRule(String prefix) implements ReconciliationScheduleRule {
    @Override
    public List<String> check(ReconciliationSchedule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
