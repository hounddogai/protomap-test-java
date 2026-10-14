package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public record DeferralReservationRequiredOwnerIdRule(String message) implements DeferralReservationRule {
    @Override
    public List<String> check(DeferralReservation item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
