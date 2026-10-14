package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalBaselineRequiredGlAccountRule(String message) implements PendingJournalBaselineRule {
    @Override
    public List<String> check(PendingJournalBaseline item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
