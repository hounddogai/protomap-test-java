package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationReservationCountryLengthRule(
        int maxLength) implements PerformanceObligationReservationRule {
    @Override
    public List<String> check(PerformanceObligationReservation item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
