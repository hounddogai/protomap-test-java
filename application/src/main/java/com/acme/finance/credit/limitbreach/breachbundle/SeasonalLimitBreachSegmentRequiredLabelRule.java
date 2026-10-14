package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLimitBreachSegmentRequiredLabelRule(String message) implements SeasonalLimitBreachSegmentRule {
    @Override
    public List<String> check(SeasonalLimitBreachSegment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
