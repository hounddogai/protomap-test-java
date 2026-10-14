package com.acme.finance.credit.collateral.segment;

import java.util.Map;

public record LabelLenientCollateralDigestAdjuster(
        Map<String, Double> factors) implements LenientCollateralDigestFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientCollateralDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
