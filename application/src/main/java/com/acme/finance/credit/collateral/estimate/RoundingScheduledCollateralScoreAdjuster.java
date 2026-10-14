package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledCollateralScoreAdjuster(double step) implements ScheduledCollateralScoreAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledCollateralScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
