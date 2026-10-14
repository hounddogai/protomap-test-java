package com.acme.finance.closeops.elimination.cycle;

import java.util.ArrayList;
import java.util.List;

public record EliminationCycleRequiredExternalRefRule(String message) implements EliminationCycleRule {
    @Override
    public List<String> check(EliminationCycle item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
