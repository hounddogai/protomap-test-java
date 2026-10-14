package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;

public record EliminationAdjustmentRequiredLabelRule(String message) implements EliminationAdjustmentRule {
    @Override
    public List<String> check(EliminationAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
