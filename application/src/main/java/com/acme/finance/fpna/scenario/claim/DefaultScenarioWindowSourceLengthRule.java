package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultScenarioWindowSourceLengthRule(int maxLength) implements DefaultScenarioWindowRule {
    @Override
    public List<String> check(DefaultScenarioWindow item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
