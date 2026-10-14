package com.acme.finance.revrec.deferral.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DeferralTierCodePrefixRule(String prefix) implements DeferralTierRule {
    @Override
    public List<String> check(DeferralTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
