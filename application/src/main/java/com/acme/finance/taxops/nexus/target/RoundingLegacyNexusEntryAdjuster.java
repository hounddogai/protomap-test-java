package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyNexusEntryAdjuster(double step) implements LegacyNexusEntryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyNexusEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
