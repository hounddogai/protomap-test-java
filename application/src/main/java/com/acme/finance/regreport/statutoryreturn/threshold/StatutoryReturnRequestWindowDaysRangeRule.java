package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnRequestWindowDaysRangeRule(int min, int max) implements StatutoryReturnRequestRule {
    @Override
    public List<String> check(StatutoryReturnRequest item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
