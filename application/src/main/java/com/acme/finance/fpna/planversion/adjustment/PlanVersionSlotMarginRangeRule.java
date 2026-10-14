package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionSlotMarginRangeRule(double min, double max) implements PlanVersionSlotRule {
    @Override
    public List<String> check(PlanVersionSlot item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
