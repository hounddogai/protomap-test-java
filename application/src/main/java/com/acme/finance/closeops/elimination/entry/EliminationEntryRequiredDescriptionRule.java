package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;

public record EliminationEntryRequiredDescriptionRule(String message) implements EliminationEntryRule {
    @Override
    public List<String> check(EliminationEntry item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
