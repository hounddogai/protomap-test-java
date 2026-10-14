package com.acme.finance.taxops.filing.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingBatchCodePrefixRule(String prefix) implements FilingBatchRule {
    @Override
    public List<String> check(FilingBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
