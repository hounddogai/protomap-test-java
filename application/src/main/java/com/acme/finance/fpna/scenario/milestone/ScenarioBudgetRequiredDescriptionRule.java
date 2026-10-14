package com.acme.finance.fpna.scenario.milestone;

import java.util.ArrayList;
import java.util.List;

public record ScenarioBudgetRequiredDescriptionRule(String message) implements ScenarioBudgetRule {
    @Override
    public List<String> check(ScenarioBudget item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
