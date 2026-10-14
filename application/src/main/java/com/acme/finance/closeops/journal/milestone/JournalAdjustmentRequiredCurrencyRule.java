package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public record JournalAdjustmentRequiredCurrencyRule(String message) implements JournalAdjustmentRule {
    @Override
    public List<String> check(JournalAdjustment item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
