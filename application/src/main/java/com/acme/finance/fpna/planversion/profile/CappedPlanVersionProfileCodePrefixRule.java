package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedPlanVersionProfileCodePrefixRule(String prefix) implements CappedPlanVersionProfileRule {
    @Override
    public List<String> check(CappedPlanVersionProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
