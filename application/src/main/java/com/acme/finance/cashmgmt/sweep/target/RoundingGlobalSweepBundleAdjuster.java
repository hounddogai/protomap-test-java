package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalSweepBundleAdjuster(double step) implements GlobalSweepBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalSweepBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
