package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalRenewalReservationLabelLengthRule(int maxLength) implements GlobalRenewalReservationRule {
    @Override
    public List<String> check(GlobalRenewalReservation item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
