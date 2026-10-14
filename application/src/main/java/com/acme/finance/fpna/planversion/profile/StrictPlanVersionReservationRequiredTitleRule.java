package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public record StrictPlanVersionReservationRequiredTitleRule(
        String message) implements StrictPlanVersionReservationRule {
    @Override
    public List<String> check(StrictPlanVersionReservation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
