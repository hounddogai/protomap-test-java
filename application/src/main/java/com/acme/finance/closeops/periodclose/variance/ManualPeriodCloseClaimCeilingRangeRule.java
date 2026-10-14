package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record ManualPeriodCloseClaimCeilingRangeRule(double min, double max) implements ManualPeriodCloseClaimRule {
    @Override
    public List<String> check(ManualPeriodCloseClaim item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
