package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralPolicyAdjuster(double step) implements CollateralPolicyStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
