package com.acme.finance.investor.distribution.manifest;

import java.util.ArrayList;
import java.util.List;

public record PendingDistributionManifestAmountRangeRule(
        double min,
        double max) implements PendingDistributionManifestRule {
    @Override
    public List<String> check(PendingDistributionManifest item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
