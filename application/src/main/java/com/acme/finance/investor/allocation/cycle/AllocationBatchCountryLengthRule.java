package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public record AllocationBatchCountryLengthRule(int maxLength) implements AllocationBatchRule {
    @Override
    public List<String> check(AllocationBatch item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
