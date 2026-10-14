package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PeriodCloseVarianceCodePrefixRule(String prefix) implements PeriodCloseVarianceRule {
    @Override
    public List<String> check(PeriodCloseVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
