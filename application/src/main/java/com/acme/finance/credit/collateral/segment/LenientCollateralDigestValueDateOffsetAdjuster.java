package com.acme.finance.credit.collateral.segment;

public record LenientCollateralDigestValueDateOffsetAdjuster(double weight) implements LenientCollateralDigestFactor {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(LenientCollateralDigest item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
