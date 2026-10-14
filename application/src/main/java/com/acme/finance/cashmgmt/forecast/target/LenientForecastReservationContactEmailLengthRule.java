package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public record LenientForecastReservationContactEmailLengthRule(
        int maxLength) implements LenientForecastReservationRule {
    @Override
    public List<String> check(LenientForecastReservation item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
