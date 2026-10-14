package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingValidationSegmentCodePrefixRule(String prefix) implements RollingValidationSegmentRule {
    @Override
    public List<String> check(RollingValidationSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
