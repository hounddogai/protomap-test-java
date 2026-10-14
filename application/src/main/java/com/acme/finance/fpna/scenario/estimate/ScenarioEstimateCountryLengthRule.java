package com.acme.finance.fpna.scenario.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScenarioEstimateCountryLengthRule(int maxLength) implements ScenarioEstimateRule {
    @Override
    public List<String> check(ScenarioEstimate item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
