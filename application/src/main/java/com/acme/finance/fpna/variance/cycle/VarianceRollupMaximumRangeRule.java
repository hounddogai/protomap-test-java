package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public record VarianceRollupMaximumRangeRule(double min, double max) implements VarianceRollupRule {
    @Override
    public List<String> check(VarianceRollup item) {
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
