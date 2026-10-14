package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DeferralBaselineCodePrefixRule(String prefix) implements DeferralBaselineRule {
    @Override
    public List<String> check(DeferralBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
