package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAllocationExceptionCountryLengthRule(int maxLength) implements SeasonalAllocationExceptionRule {
    @Override
    public List<String> check(SeasonalAllocationException item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
