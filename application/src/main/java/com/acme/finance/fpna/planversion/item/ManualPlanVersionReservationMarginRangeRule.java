package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionReservationMarginRangeRule(
        double min,
        double max) implements ManualPlanVersionReservationRule {
    @Override
    public List<String> check(ManualPlanVersionReservation item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
