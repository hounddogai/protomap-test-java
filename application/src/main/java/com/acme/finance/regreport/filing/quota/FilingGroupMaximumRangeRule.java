package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.List;

public record FilingGroupMaximumRangeRule(double min, double max) implements FilingGroupRule {
    @Override
    public List<String> check(FilingGroup item) {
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
