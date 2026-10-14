package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnReservationRequiredNameRule(
        String message) implements LegacyStatutoryReturnReservationRule {
    @Override
    public List<String> check(LegacyStatutoryReturnReservation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
