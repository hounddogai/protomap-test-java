package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record CappedAmortizationReservationAmountRangeRule(
        double min,
        double max) implements CappedAmortizationReservationRule {
    @Override
    public List<String> check(CappedAmortizationReservation item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
