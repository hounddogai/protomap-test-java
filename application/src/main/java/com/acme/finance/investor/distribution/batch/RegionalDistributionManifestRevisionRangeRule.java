package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record RegionalDistributionManifestRevisionRangeRule(
        int min,
        int max) implements RegionalDistributionManifestRule {
    @Override
    public List<String> check(RegionalDistributionManifest item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
