package com.acme.finance.revrec.deferral.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DeferralBundleCodePrefixRule(String prefix) implements DeferralBundleRule {
    @Override
    public List<String> check(DeferralBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
