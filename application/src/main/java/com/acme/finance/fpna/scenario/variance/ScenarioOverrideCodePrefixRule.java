package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScenarioOverrideCodePrefixRule(String prefix) implements ScenarioOverrideRule {
    @Override
    public List<String> check(ScenarioOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
