package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionMappingInterestRateRangeRule(double min, double max) implements PlanVersionMappingRule {
    @Override
    public List<String> check(PlanVersionMapping item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
