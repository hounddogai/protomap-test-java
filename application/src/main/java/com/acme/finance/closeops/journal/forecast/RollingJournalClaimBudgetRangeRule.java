package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalClaimBudgetRangeRule(double min, double max) implements RollingJournalClaimRule {
    @Override
    public List<String> check(RollingJournalClaim item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
