package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioSummaryRetriesRangeRule(int min, int max) implements CappedScenarioSummaryRule {
    @Override
    public List<String> check(CappedScenarioSummary item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
