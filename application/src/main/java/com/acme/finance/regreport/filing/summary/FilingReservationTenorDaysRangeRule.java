package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public record FilingReservationTenorDaysRangeRule(int min, int max) implements FilingReservationRule {
    @Override
    public List<String> check(FilingReservation item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
