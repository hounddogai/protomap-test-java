package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record JournalAssignmentDiscountRangeRule(double min, double max) implements JournalAssignmentRule {
    @Override
    public List<String> check(JournalAssignment item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
