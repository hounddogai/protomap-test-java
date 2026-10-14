package com.acme.finance.regreport.validation.reservation;

import java.util.Map;

public record CountryValidationReservationAdjuster(
        Map<String, Double> factors) implements ValidationReservationModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ValidationReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
