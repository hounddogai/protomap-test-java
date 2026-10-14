package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachTemplateVersionRangeRule(int min, int max) implements LimitBreachTemplateRule {
    @Override
    public List<String> check(LimitBreachTemplate item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
