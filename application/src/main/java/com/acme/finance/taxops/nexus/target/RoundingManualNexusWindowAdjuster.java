package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualNexusWindowAdjuster(double step) implements ManualNexusWindowAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualNexusWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
