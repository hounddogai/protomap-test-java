package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedRatingPlanCodePrefixRule(String prefix) implements CappedRatingPlanRule {
    @Override
    public List<String> check(CappedRatingPlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
