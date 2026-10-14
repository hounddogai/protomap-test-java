package com.acme.finance.credit.collateral.collateralcycle;

public record MinimumCollateralReservationAdjuster(double minimum) implements CollateralReservationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
