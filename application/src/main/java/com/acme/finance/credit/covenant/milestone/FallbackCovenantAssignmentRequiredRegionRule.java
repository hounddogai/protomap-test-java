package com.acme.finance.credit.covenant.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackCovenantAssignmentRequiredRegionRule(String message) implements FallbackCovenantAssignmentRule {
    @Override
    public List<String> check(FallbackCovenantAssignment item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
