package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record FilingReservationFloorValueRangeRule(double min, double max) implements FilingReservationRule {
    @Override
    public List<String> check(FilingReservation item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
