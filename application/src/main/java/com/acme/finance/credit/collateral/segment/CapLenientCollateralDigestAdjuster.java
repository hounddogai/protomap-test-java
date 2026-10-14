package com.acme.finance.credit.collateral.segment;

public record CapLenientCollateralDigestAdjuster(double cap) implements LenientCollateralDigestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientCollateralDigest item, double value) {
        return Math.min(value, cap);
    }
}
