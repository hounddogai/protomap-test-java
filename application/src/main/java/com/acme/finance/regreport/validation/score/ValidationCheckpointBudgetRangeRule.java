package com.acme.finance.regreport.validation.score;

import java.util.ArrayList;
import java.util.List;

public record ValidationCheckpointBudgetRangeRule(double min, double max) implements ValidationCheckpointRule {
    @Override
    public List<String> check(ValidationCheckpoint item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
