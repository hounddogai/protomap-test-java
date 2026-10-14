package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictPlanVersionThresholdCodePrefixRule(String prefix) implements StrictPlanVersionThresholdRule {
    @Override
    public List<String> check(StrictPlanVersionThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
