package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackRightOfUseSegmentCodePrefixRule(String prefix) implements FallbackRightOfUseSegmentRule {
    @Override
    public List<String> check(FallbackRightOfUseSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
