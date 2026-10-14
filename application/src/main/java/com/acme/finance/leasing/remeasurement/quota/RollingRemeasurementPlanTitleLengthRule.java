package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;

public record RollingRemeasurementPlanTitleLengthRule(int maxLength) implements RollingRemeasurementPlanRule {
    @Override
    public List<String> check(RollingRemeasurementPlan item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
