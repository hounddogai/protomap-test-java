package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledScenarioSummaryCodePrefixRule(String prefix) implements ScheduledScenarioSummaryRule {
    @Override
    public List<String> check(ScheduledScenarioSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
