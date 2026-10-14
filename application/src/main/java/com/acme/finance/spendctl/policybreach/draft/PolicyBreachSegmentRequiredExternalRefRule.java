package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachSegmentRequiredExternalRefRule(String message) implements PolicyBreachSegmentRule {
    @Override
    public List<String> check(PolicyBreachSegment item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
