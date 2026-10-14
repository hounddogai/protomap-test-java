package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackSweepOverrideAdjuster(double step) implements FallbackSweepOverrideModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackSweepOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
