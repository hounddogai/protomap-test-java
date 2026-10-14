package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyTaxReturnVarianceCodePrefixRule(String prefix) implements LegacyTaxReturnVarianceRule {
    @Override
    public List<String> check(LegacyTaxReturnVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
