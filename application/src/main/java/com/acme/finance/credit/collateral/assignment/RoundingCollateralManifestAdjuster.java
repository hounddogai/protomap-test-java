package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralManifestAdjuster(double step) implements CollateralManifestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
