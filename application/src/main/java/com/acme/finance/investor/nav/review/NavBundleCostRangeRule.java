package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public record NavBundleCostRangeRule(double min, double max) implements NavBundleRule {
    @Override
    public List<String> check(NavBundle item) {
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
