package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualNexusRecordAdjuster(double step) implements ManualNexusRecordStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualNexusRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
