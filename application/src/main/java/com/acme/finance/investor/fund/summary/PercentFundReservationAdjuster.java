package com.acme.finance.investor.fund.summary;

public record PercentFundReservationAdjuster(double percent) implements FundReservationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
