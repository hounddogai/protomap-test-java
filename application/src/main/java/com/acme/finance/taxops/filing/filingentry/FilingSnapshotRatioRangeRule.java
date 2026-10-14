package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.List;

public record FilingSnapshotRatioRangeRule(double min, double max) implements FilingSnapshotRule {
    @Override
    public List<String> check(FilingSnapshot item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
