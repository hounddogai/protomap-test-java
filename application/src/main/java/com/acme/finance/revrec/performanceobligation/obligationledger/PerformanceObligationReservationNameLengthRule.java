package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationReservationNameLengthRule(
        int maxLength) implements PerformanceObligationReservationRule {
    @Override
    public List<String> check(PerformanceObligationReservation item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
