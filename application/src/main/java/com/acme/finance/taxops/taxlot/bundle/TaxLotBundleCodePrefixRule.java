package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxLotBundleCodePrefixRule(String prefix) implements TaxLotBundleRule {
    @Override
    public List<String> check(TaxLotBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
