package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public record TieredLeaseScoreCeilingRangeRule(double min, double max) implements TieredLeaseScoreRule {
    @Override
    public List<String> check(TieredLeaseScore item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
