package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationReservationUpdatedAtRangeRule(
        int min,
        int max) implements WeightedAmortizationReservationRule {
    @Override
    public List<String> check(WeightedAmortizationReservation item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
