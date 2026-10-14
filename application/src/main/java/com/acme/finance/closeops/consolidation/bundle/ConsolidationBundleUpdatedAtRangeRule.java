package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationBundleUpdatedAtRangeRule(int min, int max) implements ConsolidationBundleRule {
    @Override
    public List<String> check(ConsolidationBundle item) {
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
