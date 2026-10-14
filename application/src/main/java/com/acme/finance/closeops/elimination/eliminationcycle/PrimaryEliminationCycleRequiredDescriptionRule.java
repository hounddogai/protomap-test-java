package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryEliminationCycleRequiredDescriptionRule(String message) implements PrimaryEliminationCycleRule {
    @Override
    public List<String> check(PrimaryEliminationCycle item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
