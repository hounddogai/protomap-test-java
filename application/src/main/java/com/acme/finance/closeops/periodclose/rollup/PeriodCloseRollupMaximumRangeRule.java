package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseRollupMaximumRangeRule(double min, double max) implements PeriodCloseRollupRule {
    @Override
    public List<String> check(PeriodCloseRollup item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
