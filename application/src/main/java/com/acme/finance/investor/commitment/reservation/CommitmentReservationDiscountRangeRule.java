package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.List;

public record CommitmentReservationDiscountRangeRule(double min, double max) implements CommitmentReservationRule {
    @Override
    public List<String> check(CommitmentReservation item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
