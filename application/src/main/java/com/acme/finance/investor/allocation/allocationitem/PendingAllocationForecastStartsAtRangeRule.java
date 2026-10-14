package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;

public record PendingAllocationForecastStartsAtRangeRule(int min, int max) implements PendingAllocationForecastRule {
    @Override
    public List<String> check(PendingAllocationForecast item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
