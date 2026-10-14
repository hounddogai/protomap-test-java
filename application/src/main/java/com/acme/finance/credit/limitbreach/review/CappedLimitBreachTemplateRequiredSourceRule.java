package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record CappedLimitBreachTemplateRequiredSourceRule(String message) implements CappedLimitBreachTemplateRule {
    @Override
    public List<String> check(CappedLimitBreachTemplate item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
