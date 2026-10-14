package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantManifestAdjuster(double step) implements CovenantManifestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
