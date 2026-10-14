package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public record WeightedScenarioCycleLabelLengthRule(int maxLength) implements WeightedScenarioCycleRule {
    @Override
    public List<String> check(WeightedScenarioCycle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
