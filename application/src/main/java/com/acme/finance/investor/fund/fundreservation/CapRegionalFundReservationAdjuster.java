package com.acme.finance.investor.fund.fundreservation;

public record CapRegionalFundReservationAdjuster(double cap) implements RegionalFundReservationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalFundReservation item, double value) {
        return Math.min(value, cap);
    }
}
