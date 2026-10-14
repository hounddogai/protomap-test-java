package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallManifestAdjuster(double step) implements CapitalCallManifestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
