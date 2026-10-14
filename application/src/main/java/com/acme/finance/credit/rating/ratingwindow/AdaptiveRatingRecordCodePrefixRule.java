package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveRatingRecordCodePrefixRule(String prefix) implements AdaptiveRatingRecordRule {
    @Override
    public List<String> check(AdaptiveRatingRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
