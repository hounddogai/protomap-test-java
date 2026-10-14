package com.acme.finance.taxops.provision.reservation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionReservationRequiredCodeRule(String message) implements ProvisionReservationRule {
    @Override
    public List<String> check(ProvisionReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
