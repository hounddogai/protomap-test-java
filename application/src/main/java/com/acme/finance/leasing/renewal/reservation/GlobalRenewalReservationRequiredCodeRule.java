package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalRenewalReservationRequiredCodeRule(String message) implements GlobalRenewalReservationRule {
    @Override
    public List<String> check(GlobalRenewalReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
