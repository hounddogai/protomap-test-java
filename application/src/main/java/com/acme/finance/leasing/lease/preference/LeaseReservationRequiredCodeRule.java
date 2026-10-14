package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public record LeaseReservationRequiredCodeRule(String message) implements LeaseReservationRule {
    @Override
    public List<String> check(LeaseReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
