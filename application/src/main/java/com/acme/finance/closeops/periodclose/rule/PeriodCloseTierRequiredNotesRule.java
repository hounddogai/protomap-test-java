package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseTierRequiredNotesRule(String message) implements PeriodCloseTierRule {
    @Override
    public List<String> check(PeriodCloseTier item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
