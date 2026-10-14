package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachTemplateCeilingRangeRule(double min, double max) implements LimitBreachTemplateRule {
    @Override
    public List<String> check(LimitBreachTemplate item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
