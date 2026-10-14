package com.acme.finance.investor.fund.reservation;

public record WeightedFundReservationMarginOffsetAdjuster(double weight) implements WeightedFundReservationStep {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(WeightedFundReservation item, double value) {
        return value + item.getMargin() * weight;
    }
}
