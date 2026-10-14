package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record DefaultJournalBundleAmountRangeRule(double min, double max) implements DefaultJournalBundleRule {
    @Override
    public List<String> check(DefaultJournalBundle item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
