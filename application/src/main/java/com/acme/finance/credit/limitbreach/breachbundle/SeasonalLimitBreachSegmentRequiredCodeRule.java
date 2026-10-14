package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLimitBreachSegmentRequiredCodeRule(String message) implements SeasonalLimitBreachSegmentRule {
    @Override
    public List<String> check(SeasonalLimitBreachSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
