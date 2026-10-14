package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.List;

public record ForecastReservationNameLengthRule(int maxLength) implements ForecastReservationRule {
    @Override
    public List<String> check(ForecastReservation item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
