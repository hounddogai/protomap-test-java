package com.acme.finance.fpna.variance.forecast;

import java.util.ArrayList;
import java.util.List;

public record VarianceReservationRequiredCurrencyRule(String message) implements VarianceReservationRule {
    @Override
    public List<String> check(VarianceReservation item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
