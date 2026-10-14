package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScenarioGroupCodePrefixRule(String prefix) implements ScenarioGroupRule {
    @Override
    public List<String> check(ScenarioGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
