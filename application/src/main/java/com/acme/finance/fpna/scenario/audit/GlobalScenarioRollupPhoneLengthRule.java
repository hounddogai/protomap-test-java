package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalScenarioRollupPhoneLengthRule(int maxLength) implements GlobalScenarioRollupRule {
    @Override
    public List<String> check(GlobalScenarioRollup item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
