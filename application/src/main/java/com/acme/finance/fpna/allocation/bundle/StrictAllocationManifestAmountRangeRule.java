package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record StrictAllocationManifestAmountRangeRule(double min, double max) implements StrictAllocationManifestRule {
    @Override
    public List<String> check(StrictAllocationManifest item) {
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
