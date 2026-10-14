package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackDeferralBundleCodePrefixRule(String prefix) implements FallbackDeferralBundleRule {
    @Override
    public List<String> check(FallbackDeferralBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
