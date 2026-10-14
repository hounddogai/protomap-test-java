package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record AllocationMappingRequiredLabelRule(String message) implements AllocationMappingRule {
    @Override
    public List<String> check(AllocationMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
