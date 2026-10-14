package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseManifestExposureRangeRule(double min, double max) implements GlobalLeaseManifestRule {
    @Override
    public List<String> check(GlobalLeaseManifest item) {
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
