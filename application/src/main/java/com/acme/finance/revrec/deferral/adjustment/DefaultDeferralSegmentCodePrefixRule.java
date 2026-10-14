package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultDeferralSegmentCodePrefixRule(String prefix) implements DefaultDeferralSegmentRule {
    @Override
    public List<String> check(DefaultDeferralSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
