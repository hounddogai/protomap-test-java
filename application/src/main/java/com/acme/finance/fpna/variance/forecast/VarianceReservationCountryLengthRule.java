package com.acme.finance.fpna.variance.forecast;

import java.util.ArrayList;
import java.util.List;

public record VarianceReservationCountryLengthRule(int maxLength) implements VarianceReservationRule {
    @Override
    public List<String> check(VarianceReservation item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
