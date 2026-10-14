package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;

public record TieredSweepCycleTaxRateRangeRule(double min, double max) implements TieredSweepCycleRule {
    @Override
    public List<String> check(TieredSweepCycle item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
