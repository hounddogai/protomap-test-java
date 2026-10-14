package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingManifestAdjuster(double step) implements FilingManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
