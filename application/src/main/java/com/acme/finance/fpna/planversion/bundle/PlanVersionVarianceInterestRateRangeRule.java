package com.acme.finance.fpna.planversion.bundle;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionVarianceInterestRateRangeRule(double min, double max) implements PlanVersionVarianceRule {
    @Override
    public List<String> check(PlanVersionVariance item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
