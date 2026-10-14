package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.List;

public record FilingSnapshotCeilingRangeRule(double min, double max) implements FilingSnapshotRule {
    @Override
    public List<String> check(FilingSnapshot item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
