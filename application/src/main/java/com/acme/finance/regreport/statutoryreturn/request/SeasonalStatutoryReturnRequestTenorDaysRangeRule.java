package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnRequestTenorDaysRangeRule(
        int min,
        int max) implements SeasonalStatutoryReturnRequestRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnRequest item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
