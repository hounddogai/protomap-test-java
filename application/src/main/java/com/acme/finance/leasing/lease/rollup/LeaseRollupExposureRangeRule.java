package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public record LeaseRollupExposureRangeRule(double min, double max) implements LeaseRollupRule {
    @Override
    public List<String> check(LeaseRollup item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
