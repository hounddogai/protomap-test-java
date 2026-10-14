package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLimitBreachSegmentCodeLengthRule(int maxLength) implements SeasonalLimitBreachSegmentRule {
    @Override
    public List<String> check(SeasonalLimitBreachSegment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
