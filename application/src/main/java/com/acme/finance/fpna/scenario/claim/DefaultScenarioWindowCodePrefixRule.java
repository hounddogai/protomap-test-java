package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultScenarioWindowCodePrefixRule(String prefix) implements DefaultScenarioWindowRule {
    @Override
    public List<String> check(DefaultScenarioWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
