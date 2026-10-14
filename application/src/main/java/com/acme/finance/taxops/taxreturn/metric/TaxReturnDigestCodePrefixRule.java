package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxReturnDigestCodePrefixRule(String prefix) implements TaxReturnDigestRule {
    @Override
    public List<String> check(TaxReturnDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
