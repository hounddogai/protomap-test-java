package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record FallbackCollateralPlanDurationMinutesRangeRule(int min, int max) implements FallbackCollateralPlanRule {
    @Override
    public List<String> check(FallbackCollateralPlan item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
