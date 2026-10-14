package com.acme.finance.taxops.taxlot.profile;

import java.util.ArrayList;
import java.util.List;

public record TaxLotReservationRequiredTitleRule(String message) implements TaxLotReservationRule {
    @Override
    public List<String> check(TaxLotReservation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
