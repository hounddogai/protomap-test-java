package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record RollingNavDigestCostRangeRule(double min, double max) implements RollingNavDigestRule {
    @Override
    public List<String> check(RollingNavDigest item) {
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
