package com.acme.finance.taxops.provision.reservation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionReservationRequiredPhoneRule(String message) implements ProvisionReservationRule {
    @Override
    public List<String> check(ProvisionReservation item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
