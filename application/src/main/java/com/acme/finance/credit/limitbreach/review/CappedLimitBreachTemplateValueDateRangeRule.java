package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record CappedLimitBreachTemplateValueDateRangeRule(int min, int max) implements CappedLimitBreachTemplateRule {
    @Override
    public List<String> check(CappedLimitBreachTemplate item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
