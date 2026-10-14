package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioSummaryRequiredCodeRule(String message) implements CappedScenarioSummaryRule {
    @Override
    public List<String> check(CappedScenarioSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
