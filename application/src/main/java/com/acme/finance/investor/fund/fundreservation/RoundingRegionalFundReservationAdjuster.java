package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalFundReservationAdjuster(double step) implements RegionalFundReservationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalFundReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
