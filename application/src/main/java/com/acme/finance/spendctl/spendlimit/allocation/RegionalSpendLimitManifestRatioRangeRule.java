package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;

public record RegionalSpendLimitManifestRatioRangeRule(
        double min,
        double max) implements RegionalSpendLimitManifestRule {
    @Override
    public List<String> check(RegionalSpendLimitManifest item) {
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
