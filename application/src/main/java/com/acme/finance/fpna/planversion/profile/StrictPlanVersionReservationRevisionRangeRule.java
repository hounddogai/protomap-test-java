package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionReservationRevisionRangeRule(
        int min,
        int max) implements StrictPlanVersionReservationRule {
    @Override
    public List<String> check(StrictPlanVersionReservation item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
