package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralBaselineCeilingRangeRule(
        double min,
        double max) implements BatchedCollateralBaselineRule {
    @Override
    public List<String> check(BatchedCollateralBaseline item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
