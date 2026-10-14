package com.acme.finance.fpna.planversion.bundle;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionBundleQuantityRangeRule(int min, int max) implements PlanVersionBundleRule {
    @Override
    public List<String> check(PlanVersionBundle item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
