package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredValidationSegmentCodePrefixRule(String prefix) implements TieredValidationSegmentRule {
    @Override
    public List<String> check(TieredValidationSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
