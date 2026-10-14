package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public record WeightedLeaseRuleGraceDaysRangeRule(int min, int max) implements WeightedLeaseRuleRule {
    @Override
    public List<String> check(WeightedLeaseRule item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
