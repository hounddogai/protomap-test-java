package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingScenarioBundleCodePrefixRule(String prefix) implements RollingScenarioBundleRule {
    @Override
    public List<String> check(RollingScenarioBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
