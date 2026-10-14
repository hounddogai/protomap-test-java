package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;

public record RegionalCollateralCycleMaximumRangeRule(double min, double max) implements RegionalCollateralCycleRule {
    @Override
    public List<String> check(RegionalCollateralCycle item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
