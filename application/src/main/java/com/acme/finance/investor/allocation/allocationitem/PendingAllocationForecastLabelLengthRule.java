package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;

public record PendingAllocationForecastLabelLengthRule(int maxLength) implements PendingAllocationForecastRule {
    @Override
    public List<String> check(PendingAllocationForecast item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
