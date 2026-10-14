package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedRatingBatchCodePrefixRule(String prefix) implements BatchedRatingBatchRule {
    @Override
    public List<String> check(BatchedRatingBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
