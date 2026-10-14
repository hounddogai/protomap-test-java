package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RollingDriverRequestThresholdRangeRule(double min, double max) implements RollingDriverRequestRule {
    @Override
    public List<String> check(RollingDriverRequest item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
