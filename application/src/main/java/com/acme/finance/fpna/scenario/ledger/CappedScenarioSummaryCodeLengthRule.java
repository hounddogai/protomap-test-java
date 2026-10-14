package com.acme.finance.fpna.scenario.ledger;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioSummaryCodeLengthRule(int maxLength) implements CappedScenarioSummaryRule {
    @Override
    public List<String> check(CappedScenarioSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
