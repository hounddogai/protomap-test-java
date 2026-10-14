package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public record TieredTaxLotReservationTitleLengthRule(int maxLength) implements TieredTaxLotReservationRule {
    @Override
    public List<String> check(TieredTaxLotReservation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
