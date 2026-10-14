package com.acme.finance.investor.fund.fundreservation;

public record MinimumRegionalFundReservationAdjuster(double minimum) implements RegionalFundReservationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalFundReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
