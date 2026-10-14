package com.acme.finance.cashmgmt.sweep.rollup;

public record MinimumSweepDraftAdjuster(double minimum) implements SweepDraftModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
