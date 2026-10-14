package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingNexusMappingAdjuster(double step) implements RollingNexusMappingFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingNexusMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
