package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public record LenientForecastReservationRequiredTimezoneRule(String message) implements LenientForecastReservationRule {
    @Override
    public List<String> check(LenientForecastReservation item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
