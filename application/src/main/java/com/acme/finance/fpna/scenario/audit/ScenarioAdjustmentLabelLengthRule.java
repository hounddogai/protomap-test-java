package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public record ScenarioAdjustmentLabelLengthRule(int maxLength) implements ScenarioAdjustmentRule {
    @Override
    public List<String> check(ScenarioAdjustment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
