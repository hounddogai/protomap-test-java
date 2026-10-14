package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavAdjustmentRequiredNotesRule(String message) implements NavAdjustmentRule {
    @Override
    public List<String> check(NavAdjustment item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
