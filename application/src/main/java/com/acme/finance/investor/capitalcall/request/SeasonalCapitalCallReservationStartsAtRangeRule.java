package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCapitalCallReservationStartsAtRangeRule(
        int min,
        int max) implements SeasonalCapitalCallReservationRule {
    @Override
    public List<String> check(SeasonalCapitalCallReservation item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
