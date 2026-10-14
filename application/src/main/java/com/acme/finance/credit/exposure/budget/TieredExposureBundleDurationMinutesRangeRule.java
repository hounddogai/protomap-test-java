package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureBundleDurationMinutesRangeRule(int min, int max) implements TieredExposureBundleRule {
    @Override
    public List<String> check(TieredExposureBundle item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
