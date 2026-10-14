package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;

public record RegionalSpendLimitManifestRateRangeRule(
        double min,
        double max) implements RegionalSpendLimitManifestRule {
    @Override
    public List<String> check(RegionalSpendLimitManifest item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
