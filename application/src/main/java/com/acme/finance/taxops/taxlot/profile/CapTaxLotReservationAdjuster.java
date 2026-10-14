package com.acme.finance.taxops.taxlot.profile;

public record CapTaxLotReservationAdjuster(double cap) implements TaxLotReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotReservation item, double value) {
        return Math.min(value, cap);
    }
}
