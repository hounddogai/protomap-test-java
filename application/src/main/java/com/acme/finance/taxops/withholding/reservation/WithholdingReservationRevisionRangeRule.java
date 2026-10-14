package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.List;

public record WithholdingReservationRevisionRangeRule(int min, int max) implements WithholdingReservationRule {
    @Override
    public List<String> check(WithholdingReservation item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
