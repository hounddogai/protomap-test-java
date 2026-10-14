package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record DriverRuleThresholdRangeRule(double min, double max) implements DriverRuleRule {
    @Override
    public List<String> check(DriverRule item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
