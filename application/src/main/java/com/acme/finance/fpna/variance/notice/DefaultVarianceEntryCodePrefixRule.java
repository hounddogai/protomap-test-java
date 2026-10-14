package com.acme.finance.fpna.variance.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultVarianceEntryCodePrefixRule(String prefix) implements DefaultVarianceEntryRule {
    @Override
    public List<String> check(DefaultVarianceEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
