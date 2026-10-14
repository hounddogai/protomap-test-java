package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingNexusRequestAdjuster(double step) implements RollingNexusRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingNexusRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
