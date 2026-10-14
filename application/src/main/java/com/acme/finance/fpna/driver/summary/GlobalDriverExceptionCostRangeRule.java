package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverExceptionCostRangeRule(double min, double max) implements GlobalDriverExceptionRule {
    @Override
    public List<String> check(GlobalDriverException item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
