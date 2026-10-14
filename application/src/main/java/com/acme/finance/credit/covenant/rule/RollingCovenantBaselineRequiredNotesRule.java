package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record RollingCovenantBaselineRequiredNotesRule(String message) implements RollingCovenantBaselineRule {
    @Override
    public List<String> check(RollingCovenantBaseline item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
