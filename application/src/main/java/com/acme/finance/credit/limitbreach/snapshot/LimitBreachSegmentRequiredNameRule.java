package com.acme.finance.credit.limitbreach.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachSegmentRequiredNameRule(String message) implements LimitBreachSegmentRule {
    @Override
    public List<String> check(LimitBreachSegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
