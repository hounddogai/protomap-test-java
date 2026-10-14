package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationSnapshotAdjuster(double step) implements ConsolidationSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
