package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastReservationExternalRefLengthRule(
        int maxLength) implements WeightedForecastReservationRule {
    @Override
    public List<String> check(WeightedForecastReservation item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
