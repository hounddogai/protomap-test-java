package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDriverOverrideMaximumRangeRule(double min, double max) implements PrimaryDriverOverrideRule {
    @Override
    public List<String> check(PrimaryDriverOverride item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
