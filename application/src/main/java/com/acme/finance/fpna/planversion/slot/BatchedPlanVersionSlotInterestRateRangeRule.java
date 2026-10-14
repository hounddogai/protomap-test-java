package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record BatchedPlanVersionSlotInterestRateRangeRule(
        double min,
        double max) implements BatchedPlanVersionSlotRule {
    @Override
    public List<String> check(BatchedPlanVersionSlot item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
