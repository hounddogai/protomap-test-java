package com.acme.finance.closeops.consolidation.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ConsolidationProfileCodePrefixRule(String prefix) implements ConsolidationProfileRule {
    @Override
    public List<String> check(ConsolidationProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
