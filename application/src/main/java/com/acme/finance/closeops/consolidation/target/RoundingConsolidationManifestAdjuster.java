package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationManifestAdjuster(double step) implements ConsolidationManifestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
