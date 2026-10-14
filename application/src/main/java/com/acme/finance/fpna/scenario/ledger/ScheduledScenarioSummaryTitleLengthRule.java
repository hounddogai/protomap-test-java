package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public record ScheduledScenarioSummaryTitleLengthRule(int maxLength) implements ScheduledScenarioSummaryRule {
    @Override
    public List<String> check(ScheduledScenarioSummary item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
