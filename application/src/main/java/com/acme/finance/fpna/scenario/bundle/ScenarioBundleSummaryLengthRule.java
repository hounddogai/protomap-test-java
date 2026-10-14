package com.acme.finance.fpna.scenario.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScenarioBundleSummaryLengthRule(int maxLength) implements ScenarioBundleRule {
    @Override
    public List<String> check(ScenarioBundle item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
