package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxReturnAdjustmentCodePrefixRule(String prefix) implements TaxReturnAdjustmentRule {
    @Override
    public List<String> check(TaxReturnAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
