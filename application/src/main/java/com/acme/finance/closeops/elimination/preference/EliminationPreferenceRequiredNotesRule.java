package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public record EliminationPreferenceRequiredNotesRule(String message) implements EliminationPreferenceRule {
    @Override
    public List<String> check(EliminationPreference item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
