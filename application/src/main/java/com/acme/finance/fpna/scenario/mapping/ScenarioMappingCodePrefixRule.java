package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScenarioMappingCodePrefixRule(String prefix) implements ScenarioMappingRule {
    @Override
    public List<String> check(ScenarioMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
