package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public record FallbackCollateralThresholdAmountRangeRule(
        double min,
        double max) implements FallbackCollateralThresholdRule {
    @Override
    public List<String> check(FallbackCollateralThreshold item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
