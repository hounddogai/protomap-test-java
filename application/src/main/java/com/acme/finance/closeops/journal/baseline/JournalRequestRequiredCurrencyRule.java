package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record JournalRequestRequiredCurrencyRule(String message) implements JournalRequestRule {
    @Override
    public List<String> check(JournalRequest item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
