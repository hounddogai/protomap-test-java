package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationMappingRequiredTitleRule(String message) implements LegacyAllocationMappingRule {
    @Override
    public List<String> check(LegacyAllocationMapping item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
