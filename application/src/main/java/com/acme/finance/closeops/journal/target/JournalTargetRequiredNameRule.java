package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public record JournalTargetRequiredNameRule(String message) implements JournalTargetRule {
    @Override
    public List<String> check(JournalTarget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
