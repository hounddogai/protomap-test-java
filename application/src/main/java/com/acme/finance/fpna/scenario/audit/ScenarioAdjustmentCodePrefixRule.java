package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScenarioAdjustmentCodePrefixRule(String prefix) implements ScenarioAdjustmentRule {
    @Override
    public List<String> check(ScenarioAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
