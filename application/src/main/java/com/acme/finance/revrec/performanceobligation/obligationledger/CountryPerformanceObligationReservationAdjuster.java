package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.Map;

public record CountryPerformanceObligationReservationAdjuster(
        Map<String, Double> factors) implements PerformanceObligationReservationAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(PerformanceObligationReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
