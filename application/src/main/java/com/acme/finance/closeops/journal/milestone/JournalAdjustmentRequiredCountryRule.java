package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public record JournalAdjustmentRequiredCountryRule(String message) implements JournalAdjustmentRule {
    @Override
    public List<String> check(JournalAdjustment item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
