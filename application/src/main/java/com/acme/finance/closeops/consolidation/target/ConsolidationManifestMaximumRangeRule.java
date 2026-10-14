package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationManifestMaximumRangeRule(double min, double max) implements ConsolidationManifestRule {
    @Override
    public List<String> check(ConsolidationManifest item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
