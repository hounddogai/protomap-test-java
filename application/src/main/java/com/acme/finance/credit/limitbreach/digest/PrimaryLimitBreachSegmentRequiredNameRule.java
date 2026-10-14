package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLimitBreachSegmentRequiredNameRule(String message) implements PrimaryLimitBreachSegmentRule {
    @Override
    public List<String> check(PrimaryLimitBreachSegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
