package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureAssignmentMinimumRangeRule(double min, double max) implements TieredExposureAssignmentRule {
    @Override
    public List<String> check(TieredExposureAssignment item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
