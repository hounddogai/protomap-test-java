package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record AllocationMappingRequiredFiscalPeriodRule(String message) implements AllocationMappingRule {
    @Override
    public List<String> check(AllocationMapping item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
