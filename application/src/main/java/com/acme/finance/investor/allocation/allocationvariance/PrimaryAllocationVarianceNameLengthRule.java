package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationVarianceNameLengthRule(int maxLength) implements PrimaryAllocationVarianceRule {
    @Override
    public List<String> check(PrimaryAllocationVariance item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
