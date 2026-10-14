package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record FilingPlanFloorValueRangeRule(double min, double max) implements FilingPlanRule {
    @Override
    public List<String> check(FilingPlan item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
