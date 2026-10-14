package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveVarianceProfileCodePrefixRule(String prefix) implements AdaptiveVarianceProfileRule {
    @Override
    public List<String> check(AdaptiveVarianceProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
