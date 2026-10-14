package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualAdjustmentFxRateRangeRule(double min, double max) implements LegacyAccrualAdjustmentRule {
    @Override
    public List<String> check(LegacyAccrualAdjustment item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
