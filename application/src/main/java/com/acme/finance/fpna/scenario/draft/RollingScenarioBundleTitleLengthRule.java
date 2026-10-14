package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public record RollingScenarioBundleTitleLengthRule(int maxLength) implements RollingScenarioBundleRule {
    @Override
    public List<String> check(RollingScenarioBundle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
