package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public record GlobalProvisionWindowMarginRangeRule(double min, double max) implements GlobalProvisionWindowRule {
    @Override
    public List<String> check(GlobalProvisionWindow item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
