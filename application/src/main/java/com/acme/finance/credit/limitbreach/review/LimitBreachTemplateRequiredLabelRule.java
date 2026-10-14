package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachTemplateRequiredLabelRule(String message) implements LimitBreachTemplateRule {
    @Override
    public List<String> check(LimitBreachTemplate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
