package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionReservationMaximumRangeRule(
        double min,
        double max) implements ManualPlanVersionReservationRule {
    @Override
    public List<String> check(ManualPlanVersionReservation item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
