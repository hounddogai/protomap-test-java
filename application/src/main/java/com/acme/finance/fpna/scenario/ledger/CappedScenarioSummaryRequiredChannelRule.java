package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioSummaryRequiredChannelRule(String message) implements CappedScenarioSummaryRule {
    @Override
    public List<String> check(CappedScenarioSummary item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
