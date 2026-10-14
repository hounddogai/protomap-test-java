package com.acme.finance.closeops.elimination.claim;

import java.util.ArrayList;
import java.util.List;

public record StrictEliminationExceptionRequiredRegionRule(String message) implements StrictEliminationExceptionRule {
    @Override
    public List<String> check(StrictEliminationException item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
