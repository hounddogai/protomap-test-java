package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCashPositionManifestMaximumRangeRule(
        double min,
        double max) implements PrimaryCashPositionManifestRule {
    @Override
    public List<String> check(PrimaryCashPositionManifest item) {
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
