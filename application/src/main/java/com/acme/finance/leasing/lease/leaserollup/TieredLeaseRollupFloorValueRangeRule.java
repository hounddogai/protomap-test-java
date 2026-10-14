package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;

public record TieredLeaseRollupFloorValueRangeRule(double min, double max) implements TieredLeaseRollupRule {
    @Override
    public List<String> check(TieredLeaseRollup item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
