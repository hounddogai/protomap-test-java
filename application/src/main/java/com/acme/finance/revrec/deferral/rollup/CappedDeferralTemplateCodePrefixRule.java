package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedDeferralTemplateCodePrefixRule(String prefix) implements CappedDeferralTemplateRule {
    @Override
    public List<String> check(CappedDeferralTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
