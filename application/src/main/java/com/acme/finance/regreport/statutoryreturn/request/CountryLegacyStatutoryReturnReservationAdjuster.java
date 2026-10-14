package com.acme.finance.regreport.statutoryreturn.request;

import java.util.Map;

public record CountryLegacyStatutoryReturnReservationAdjuster(
        Map<String, Double> factors) implements LegacyStatutoryReturnReservationFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(LegacyStatutoryReturnReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
