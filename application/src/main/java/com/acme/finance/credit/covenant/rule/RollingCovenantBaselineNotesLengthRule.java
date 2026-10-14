package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record RollingCovenantBaselineNotesLengthRule(int maxLength) implements RollingCovenantBaselineRule {
    @Override
    public List<String> check(RollingCovenantBaseline item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
