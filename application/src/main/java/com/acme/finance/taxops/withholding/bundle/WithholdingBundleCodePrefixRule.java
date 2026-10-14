package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingBundleCodePrefixRule(String prefix) implements WithholdingBundleRule {
    @Override
    public List<String> check(WithholdingBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
