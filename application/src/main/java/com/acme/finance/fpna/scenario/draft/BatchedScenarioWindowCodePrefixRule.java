package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedScenarioWindowCodePrefixRule(String prefix) implements BatchedScenarioWindowRule {
    @Override
    public List<String> check(BatchedScenarioWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
