package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackSweepOverrideTimezoneLengthRule(int maxLength) implements FallbackSweepOverrideRule {
    @Override
    public List<String> check(FallbackSweepOverride item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
