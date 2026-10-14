package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record EliminationPlanCodeLengthRule(int maxLength) implements EliminationPlanRule {
    @Override
    public List<String> check(EliminationPlan item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
