package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StatutoryReturnSegmentCodePrefixRule(String prefix) implements StatutoryReturnSegmentRule {
    @Override
    public List<String> check(StatutoryReturnSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
