package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;

public record AllocationExceptionRequiredCountryRule(String message) implements AllocationExceptionRule {
    @Override
    public List<String> check(AllocationException item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
