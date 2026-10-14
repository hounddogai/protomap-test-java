package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionReservationRequiredRegionRule(String message) implements PlanVersionReservationRule {
    @Override
    public List<String> check(PlanVersionReservation item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
