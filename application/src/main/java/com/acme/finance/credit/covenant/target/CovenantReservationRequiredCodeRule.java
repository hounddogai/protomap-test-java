package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;

public record CovenantReservationRequiredCodeRule(String message) implements CovenantReservationRule {
    @Override
    public List<String> check(CovenantReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
