package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.List;

public record CommitmentReservationActiveGuardRule(double limit) implements CommitmentReservationRule {
    @Override
    public List<String> check(CommitmentReservation item) {
        if (item.isActive() && item.getMaximum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("maximum %s exceeds %s while active", item.getMaximum(), limit)));
        }
        return new ArrayList<>();
    }
}
