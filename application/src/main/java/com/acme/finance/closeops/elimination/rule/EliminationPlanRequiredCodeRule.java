package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record EliminationPlanRequiredCodeRule(String message) implements EliminationPlanRule {
    @Override
    public List<String> check(EliminationPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
