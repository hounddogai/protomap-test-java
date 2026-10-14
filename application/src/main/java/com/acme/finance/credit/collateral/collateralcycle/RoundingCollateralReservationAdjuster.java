package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralReservationAdjuster(double step) implements CollateralReservationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
