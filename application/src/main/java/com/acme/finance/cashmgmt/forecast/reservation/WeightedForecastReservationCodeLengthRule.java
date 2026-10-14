package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastReservationCodeLengthRule(int maxLength) implements WeightedForecastReservationRule {
    @Override
    public List<String> check(WeightedForecastReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
