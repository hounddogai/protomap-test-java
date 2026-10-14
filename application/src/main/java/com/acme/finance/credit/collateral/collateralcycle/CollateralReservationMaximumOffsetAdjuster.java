package com.acme.finance.credit.collateral.collateralcycle;

public record CollateralReservationMaximumOffsetAdjuster(double weight) implements CollateralReservationModifier {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(CollateralReservation item, double value) {
        return value + item.getMaximum() * weight;
    }
}
