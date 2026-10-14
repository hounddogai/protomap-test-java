package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public record LenientForecastReservationRequiredCodeRule(String message) implements LenientForecastReservationRule {
    @Override
    public List<String> check(LenientForecastReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
