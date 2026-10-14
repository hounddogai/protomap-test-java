package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnReservationRequiredCodeRule(String message) implements TaxReturnReservationRule {
    @Override
    public List<String> check(TaxReturnReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
