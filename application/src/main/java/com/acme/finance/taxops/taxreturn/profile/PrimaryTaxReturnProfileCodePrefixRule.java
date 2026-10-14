package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryTaxReturnProfileCodePrefixRule(String prefix) implements PrimaryTaxReturnProfileRule {
    @Override
    public List<String> check(PrimaryTaxReturnProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
