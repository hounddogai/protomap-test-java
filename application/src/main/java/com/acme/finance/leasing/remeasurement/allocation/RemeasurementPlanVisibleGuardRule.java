package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementPlanVisibleGuardRule(double limit) implements RemeasurementPlanRule {
    @Override
    public List<String> check(RemeasurementPlan item) {
        if (item.isVisible() && item.getMargin() > limit) {
            return new ArrayList<>(List.of(
                    String.format("margin %s exceeds %s while visible", item.getMargin(), limit)));
        }
        return new ArrayList<>();
    }
}
