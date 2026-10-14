package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCovenantBaselineCreatedAtRangeRule(int min, int max) implements AdaptiveCovenantBaselineRule {
    @Override
    public List<String> check(AdaptiveCovenantBaseline item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
