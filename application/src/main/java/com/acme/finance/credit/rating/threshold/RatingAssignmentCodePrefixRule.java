package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingAssignmentCodePrefixRule(String prefix) implements RatingAssignmentRule {
    @Override
    public List<String> check(RatingAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
