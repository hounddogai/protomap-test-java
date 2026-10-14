package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTaxReturnProfileThresholdRangeRule(double min, double max) implements PrimaryTaxReturnProfileRule {
    @Override
    public List<String> check(PrimaryTaxReturnProfile item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
