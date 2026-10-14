package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public record DriverThresholdWindowDaysRangeRule(int min, int max) implements DriverThresholdRule {
    @Override
    public List<String> check(DriverThreshold item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
