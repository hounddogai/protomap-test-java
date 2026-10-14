package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DeferralThresholdCodePrefixRule(String prefix) implements DeferralThresholdRule {
    @Override
    public List<String> check(DeferralThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
