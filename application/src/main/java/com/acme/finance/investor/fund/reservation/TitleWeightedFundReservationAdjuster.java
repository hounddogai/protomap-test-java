package com.acme.finance.investor.fund.reservation;

import java.util.Map;

public record TitleWeightedFundReservationAdjuster(Map<String, Double> factors) implements WeightedFundReservationStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedFundReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
