package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedAmortizationReservationTitleLengthRule(
        int maxLength) implements WeightedAmortizationReservationRule {
    @Override
    public List<String> check(WeightedAmortizationReservation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
