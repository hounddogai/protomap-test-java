package com.acme.finance.spendctl.spendlimit.request;

public record PercentSpendLimitReservationAdjuster(double percent) implements SpendLimitReservationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
