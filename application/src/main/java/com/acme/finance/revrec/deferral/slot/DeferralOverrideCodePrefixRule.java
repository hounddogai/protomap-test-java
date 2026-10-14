package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DeferralOverrideCodePrefixRule(String prefix) implements DeferralOverrideRule {
    @Override
    public List<String> check(DeferralOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
