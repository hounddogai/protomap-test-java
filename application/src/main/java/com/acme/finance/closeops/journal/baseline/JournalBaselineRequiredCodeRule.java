package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record JournalBaselineRequiredCodeRule(String message) implements JournalBaselineRule {
    @Override
    public List<String> check(JournalBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
