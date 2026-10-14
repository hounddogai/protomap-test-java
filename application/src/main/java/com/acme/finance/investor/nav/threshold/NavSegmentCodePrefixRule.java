package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NavSegmentCodePrefixRule(String prefix) implements NavSegmentRule {
    @Override
    public List<String> check(NavSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
