package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingTaxReturnGroupCodePrefixRule(String prefix) implements RollingTaxReturnGroupRule {
    @Override
    public List<String> check(RollingTaxReturnGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
