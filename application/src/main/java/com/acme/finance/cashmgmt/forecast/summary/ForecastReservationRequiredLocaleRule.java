package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.List;

public record ForecastReservationRequiredLocaleRule(String message) implements ForecastReservationRule {
    @Override
    public List<String> check(ForecastReservation item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
