package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationReservationRequiredCountryRule(
        String message) implements PerformanceObligationReservationRule {
    @Override
    public List<String> check(PerformanceObligationReservation item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
