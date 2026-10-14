package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveCollateralClaimAdjuster(double step) implements AdaptiveCollateralClaimFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveCollateralClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
