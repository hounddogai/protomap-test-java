package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedRatingBatchCodePrefixRule(String prefix) implements WeightedRatingBatchRule {
    @Override
    public List<String> check(WeightedRatingBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
