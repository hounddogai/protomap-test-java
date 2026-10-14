package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record BatchedScenarioOverrideBookingDateRangeRule(int min, int max) implements BatchedScenarioOverrideRule {
    @Override
    public List<String> check(BatchedScenarioOverride item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
