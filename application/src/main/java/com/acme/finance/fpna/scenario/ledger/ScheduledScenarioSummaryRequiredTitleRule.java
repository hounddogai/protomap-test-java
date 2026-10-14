package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public record ScheduledScenarioSummaryRequiredTitleRule(String message) implements ScheduledScenarioSummaryRule {
    @Override
    public List<String> check(ScheduledScenarioSummary item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
