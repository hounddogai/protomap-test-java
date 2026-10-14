package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record JournalBaselineRequiredLabelRule(String message) implements JournalBaselineRule {
    @Override
    public List<String> check(JournalBaseline item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
