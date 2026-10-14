package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DeferralDigestCodePrefixRule(String prefix) implements DeferralDigestRule {
    @Override
    public List<String> check(DeferralDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
