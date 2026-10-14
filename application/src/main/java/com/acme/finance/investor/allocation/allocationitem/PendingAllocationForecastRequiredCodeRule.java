package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;

public record PendingAllocationForecastRequiredCodeRule(String message) implements PendingAllocationForecastRule {
    @Override
    public List<String> check(PendingAllocationForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
