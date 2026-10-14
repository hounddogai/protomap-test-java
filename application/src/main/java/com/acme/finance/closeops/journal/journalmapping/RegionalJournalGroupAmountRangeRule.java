package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalGroupAmountRangeRule(double min, double max) implements RegionalJournalGroupRule {
    @Override
    public List<String> check(RegionalJournalGroup item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
