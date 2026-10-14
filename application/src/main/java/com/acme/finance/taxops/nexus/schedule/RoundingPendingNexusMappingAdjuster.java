package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingNexusMappingAdjuster(double step) implements PendingNexusMappingStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingNexusMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
