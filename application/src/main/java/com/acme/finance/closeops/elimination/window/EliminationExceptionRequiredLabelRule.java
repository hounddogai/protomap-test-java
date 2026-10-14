package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.List;

public record EliminationExceptionRequiredLabelRule(String message) implements EliminationExceptionRule {
    @Override
    public List<String> check(EliminationException item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
