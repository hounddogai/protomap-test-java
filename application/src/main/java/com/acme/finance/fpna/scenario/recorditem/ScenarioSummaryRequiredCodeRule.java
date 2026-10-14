package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ScenarioSummaryRequiredCodeRule(String message) implements ScenarioSummaryRule {
    @Override
    public List<String> check(ScenarioSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
