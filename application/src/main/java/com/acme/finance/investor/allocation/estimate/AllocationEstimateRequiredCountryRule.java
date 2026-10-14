package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationEstimateRequiredCountryRule(String message) implements AllocationEstimateRule {
    @Override
    public List<String> check(AllocationEstimate item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
