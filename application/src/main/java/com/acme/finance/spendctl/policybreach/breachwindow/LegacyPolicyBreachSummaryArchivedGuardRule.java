package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record LegacyPolicyBreachSummaryArchivedGuardRule(int limit) implements LegacyPolicyBreachSummaryRule {
    @Override
    public List<String> check(LegacyPolicyBreachSummary item) {
        if (item.isArchived() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while archived", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
