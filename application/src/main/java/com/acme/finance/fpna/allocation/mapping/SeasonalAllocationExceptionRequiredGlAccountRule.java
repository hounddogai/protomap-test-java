package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAllocationExceptionRequiredGlAccountRule(
        String message) implements SeasonalAllocationExceptionRule {
    @Override
    public List<String> check(SeasonalAllocationException item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
