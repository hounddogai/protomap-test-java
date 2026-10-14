package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackHeadcountPlanBundleCodePrefixRule(String prefix) implements FallbackHeadcountPlanBundleRule {
    @Override
    public List<String> check(FallbackHeadcountPlanBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
