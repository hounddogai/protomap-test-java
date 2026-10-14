package com.acme.finance.taxops.provision.reservation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionReservationNotesLengthRule(int maxLength) implements ProvisionReservationRule {
    @Override
    public List<String> check(ProvisionReservation item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
