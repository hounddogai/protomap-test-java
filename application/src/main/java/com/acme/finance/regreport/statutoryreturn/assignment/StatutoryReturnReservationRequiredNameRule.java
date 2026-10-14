package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnReservationRequiredNameRule(String message) implements StatutoryReturnReservationRule {
    @Override
    public List<String> check(StatutoryReturnReservation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
