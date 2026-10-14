package com.acme.finance.credit.collateral.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CollateralSnapshotMarginRangeRule(double min, double max) implements CollateralSnapshotRule {
    @Override
    public List<String> check(CollateralSnapshot item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
