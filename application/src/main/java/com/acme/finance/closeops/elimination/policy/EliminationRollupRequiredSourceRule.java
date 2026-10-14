package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.List;

public record EliminationRollupRequiredSourceRule(String message) implements EliminationRollupRule {
    @Override
    public List<String> check(EliminationRollup item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
