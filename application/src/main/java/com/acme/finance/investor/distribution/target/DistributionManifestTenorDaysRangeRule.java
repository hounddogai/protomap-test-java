package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.List;

public record DistributionManifestTenorDaysRangeRule(int min, int max) implements DistributionManifestRule {
    @Override
    public List<String> check(DistributionManifest item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
