package com.acme.finance.fpna.planversion.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PlanVersionVarianceCodePrefixRule(String prefix) implements PlanVersionVarianceRule {
    @Override
    public List<String> check(PlanVersionVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
