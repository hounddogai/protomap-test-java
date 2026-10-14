package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioSummaryRequiredNameRule(String message) implements CappedScenarioSummaryRule {
    @Override
    public List<String> check(CappedScenarioSummary item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
