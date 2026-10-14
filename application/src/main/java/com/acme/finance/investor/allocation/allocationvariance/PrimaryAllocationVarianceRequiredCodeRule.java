package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationVarianceRequiredCodeRule(String message) implements PrimaryAllocationVarianceRule {
    @Override
    public List<String> check(PrimaryAllocationVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
