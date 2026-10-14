package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveRatingCycleCodePrefixRule(String prefix) implements AdaptiveRatingCycleRule {
    @Override
    public List<String> check(AdaptiveRatingCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
