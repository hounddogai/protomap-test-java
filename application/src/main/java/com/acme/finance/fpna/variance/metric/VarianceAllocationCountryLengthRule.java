package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public record VarianceAllocationCountryLengthRule(int maxLength) implements VarianceAllocationRule {
    @Override
    public List<String> check(VarianceAllocation item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
