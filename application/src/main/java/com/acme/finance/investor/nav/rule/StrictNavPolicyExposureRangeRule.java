package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public record StrictNavPolicyExposureRangeRule(double min, double max) implements StrictNavPolicyRule {
    @Override
    public List<String> check(StrictNavPolicy item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
