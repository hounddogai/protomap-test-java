package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public record ScenarioSnapshotCurrencyLengthRule(int maxLength) implements ScenarioSnapshotRule {
    @Override
    public List<String> check(ScenarioSnapshot item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
