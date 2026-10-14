package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public record TieredTaxLotReservationRequiredCodeRule(String message) implements TieredTaxLotReservationRule {
    @Override
    public List<String> check(TieredTaxLotReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
