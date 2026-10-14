package com.acme.finance.fpna.driver.cycle;

import java.util.ArrayList;
import java.util.List;

public record DriverCheckpointDiscountRangeRule(double min, double max) implements DriverCheckpointRule {
    @Override
    public List<String> check(DriverCheckpoint item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
