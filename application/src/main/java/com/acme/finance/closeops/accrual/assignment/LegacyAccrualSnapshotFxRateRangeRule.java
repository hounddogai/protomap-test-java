package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualSnapshotFxRateRangeRule(double min, double max) implements LegacyAccrualSnapshotRule {
    @Override
    public List<String> check(LegacyAccrualSnapshot item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
