package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLimitBreachSegmentSummaryLengthRule(int maxLength) implements SeasonalLimitBreachSegmentRule {
    @Override
    public List<String> check(SeasonalLimitBreachSegment item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
