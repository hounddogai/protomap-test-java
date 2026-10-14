package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScenarioAllocationCodePrefixRule(String prefix) implements ScenarioAllocationRule {
    @Override
    public List<String> check(ScenarioAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
