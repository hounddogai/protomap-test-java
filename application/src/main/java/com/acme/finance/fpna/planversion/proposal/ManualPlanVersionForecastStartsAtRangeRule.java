package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionForecastStartsAtRangeRule(int min, int max) implements ManualPlanVersionForecastRule {
    @Override
    public List<String> check(ManualPlanVersionForecast item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
