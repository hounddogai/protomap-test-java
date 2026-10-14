package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedNexusProfileAdjuster(double step) implements BatchedNexusProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedNexusProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
