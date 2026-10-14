package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedScenarioMilestoneCodePrefixRule(String prefix) implements CappedScenarioMilestoneRule {
    @Override
    public List<String> check(CappedScenarioMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
