package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionForecastAttemptsRangeRule(int min, int max) implements PlanVersionForecastRule {
    @Override
    public List<String> check(PlanVersionForecast item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
