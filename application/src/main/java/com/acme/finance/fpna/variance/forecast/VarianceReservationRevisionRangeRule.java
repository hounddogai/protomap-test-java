package com.acme.finance.fpna.variance.forecast;

import java.util.ArrayList;
import java.util.List;

public record VarianceReservationRevisionRangeRule(int min, int max) implements VarianceReservationRule {
    @Override
    public List<String> check(VarianceReservation item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
