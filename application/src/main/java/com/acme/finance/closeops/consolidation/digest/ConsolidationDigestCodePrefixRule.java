package com.acme.finance.closeops.consolidation.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ConsolidationDigestCodePrefixRule(String prefix) implements ConsolidationDigestRule {
    @Override
    public List<String> check(ConsolidationDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
