package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnReservationRequiredNameRule(String message) implements TaxReturnReservationRule {
    @Override
    public List<String> check(TaxReturnReservation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
