package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;

public record RegionalExposureSnapshotMinimumRangeRule(double min, double max) implements RegionalExposureSnapshotRule {
    @Override
    public List<String> check(RegionalExposureSnapshot item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
