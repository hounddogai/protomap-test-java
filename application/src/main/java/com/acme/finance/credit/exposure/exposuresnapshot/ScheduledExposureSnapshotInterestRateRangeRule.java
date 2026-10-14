package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledExposureSnapshotInterestRateRangeRule(
        double min,
        double max) implements ScheduledExposureSnapshotRule {
    @Override
    public List<String> check(ScheduledExposureSnapshot item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
