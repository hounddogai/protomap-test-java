package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionReservationVersionRangeRule(
        int min,
        int max) implements StrictPlanVersionReservationRule {
    @Override
    public List<String> check(StrictPlanVersionReservation item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
