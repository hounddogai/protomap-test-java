package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record RegionalLeasePlanRateRangeRule(double min, double max) implements RegionalLeasePlanRule {
    @Override
    public List<String> check(RegionalLeasePlan item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
