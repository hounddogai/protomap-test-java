package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionAllocationMarginRangeRule(double min, double max) implements PlanVersionAllocationRule {
    @Override
    public List<String> check(PlanVersionAllocation item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
