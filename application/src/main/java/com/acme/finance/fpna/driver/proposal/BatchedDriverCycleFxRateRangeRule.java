package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public record BatchedDriverCycleFxRateRangeRule(double min, double max) implements BatchedDriverCycleRule {
    @Override
    public List<String> check(BatchedDriverCycle item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
