package com.acme.finance.closeops.consolidation.profile;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationProfileMaximumRangeRule(double min, double max) implements ConsolidationProfileRule {
    @Override
    public List<String> check(ConsolidationProfile item) {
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
