package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.List;

public record CommitmentReservationRequiredCodeRule(String message) implements CommitmentReservationRule {
    @Override
    public List<String> check(CommitmentReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
