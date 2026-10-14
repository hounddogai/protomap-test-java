package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CovenantDigestCodePrefixRule(String prefix) implements CovenantDigestRule {
    @Override
    public List<String> check(CovenantDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
