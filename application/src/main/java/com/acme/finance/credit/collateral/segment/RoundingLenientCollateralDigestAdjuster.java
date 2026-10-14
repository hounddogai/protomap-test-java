package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientCollateralDigestAdjuster(double step) implements LenientCollateralDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientCollateralDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
