package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public record StrictNavPolicyMaximumRangeRule(double min, double max) implements StrictNavPolicyRule {
    @Override
    public List<String> check(StrictNavPolicy item) {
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
