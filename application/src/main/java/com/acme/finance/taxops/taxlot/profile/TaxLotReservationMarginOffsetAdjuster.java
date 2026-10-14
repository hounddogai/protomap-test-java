package com.acme.finance.taxops.taxlot.profile;

public record TaxLotReservationMarginOffsetAdjuster(double weight) implements TaxLotReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(TaxLotReservation item, double value) {
        return value + item.getMargin() * weight;
    }
}
