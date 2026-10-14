package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementClaimLimitRangeRule(int min, int max) implements RemeasurementClaimRule {
    @Override
    public List<String> check(RemeasurementClaim item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
