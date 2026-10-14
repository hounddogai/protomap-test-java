package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingPlanCodePrefixRule(String prefix) implements RatingPlanRule {
    @Override
    public List<String> check(RatingPlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
