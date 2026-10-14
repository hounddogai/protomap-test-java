package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationReservationCodeLengthRule(
        int maxLength) implements PrimaryConsolidationReservationRule {
    @Override
    public List<String> check(PrimaryConsolidationReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
