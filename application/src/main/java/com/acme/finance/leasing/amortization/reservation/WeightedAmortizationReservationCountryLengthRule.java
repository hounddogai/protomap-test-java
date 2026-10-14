package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationReservationCountryLengthRule(
        int maxLength) implements WeightedAmortizationReservationRule {
    @Override
    public List<String> check(WeightedAmortizationReservation item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
