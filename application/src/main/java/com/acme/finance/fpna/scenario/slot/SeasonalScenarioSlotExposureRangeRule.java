package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScenarioSlotExposureRangeRule(double min, double max) implements SeasonalScenarioSlotRule {
    @Override
    public List<String> check(SeasonalScenarioSlot item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
