package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingMilestoneCodePrefixRule(String prefix) implements RatingMilestoneRule {
    @Override
    public List<String> check(RatingMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
