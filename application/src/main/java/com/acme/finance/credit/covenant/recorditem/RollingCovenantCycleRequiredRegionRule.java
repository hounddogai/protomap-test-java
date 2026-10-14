package com.acme.finance.credit.covenant.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingCovenantCycleRequiredRegionRule(String message) implements RollingCovenantCycleRule {
    @Override
    public List<String> check(RollingCovenantCycle item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
