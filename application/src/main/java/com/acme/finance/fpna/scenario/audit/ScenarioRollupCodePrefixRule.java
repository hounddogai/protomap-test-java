package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScenarioRollupCodePrefixRule(String prefix) implements ScenarioRollupRule {
    @Override
    public List<String> check(ScenarioRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
