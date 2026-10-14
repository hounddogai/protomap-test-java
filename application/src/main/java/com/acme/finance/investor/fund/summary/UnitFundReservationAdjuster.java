package com.acme.finance.investor.fund.summary;

import java.util.Map;

public record UnitFundReservationAdjuster(Map<String, Double> factors) implements FundReservationModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(FundReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
