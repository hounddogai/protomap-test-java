package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseBundleUpdatedAtRangeRule(int min, int max) implements RightOfUseBundleRule {
    @Override
    public List<String> check(RightOfUseBundle item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
