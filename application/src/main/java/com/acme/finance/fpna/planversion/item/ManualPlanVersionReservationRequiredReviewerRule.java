package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionReservationRequiredReviewerRule(
        String message) implements ManualPlanVersionReservationRule {
    @Override
    public List<String> check(ManualPlanVersionReservation item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
