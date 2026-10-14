package com.acme.finance.credit.collateral.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralClaimAdjuster(double step) implements CollateralClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
