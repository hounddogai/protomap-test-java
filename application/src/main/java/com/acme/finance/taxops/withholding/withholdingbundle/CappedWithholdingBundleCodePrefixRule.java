package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedWithholdingBundleCodePrefixRule(String prefix) implements CappedWithholdingBundleRule {
    @Override
    public List<String> check(CappedWithholdingBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
