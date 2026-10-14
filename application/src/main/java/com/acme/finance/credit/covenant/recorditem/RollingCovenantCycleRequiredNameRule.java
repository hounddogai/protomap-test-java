package com.acme.finance.credit.covenant.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingCovenantCycleRequiredNameRule(String message) implements RollingCovenantCycleRule {
    @Override
    public List<String> check(RollingCovenantCycle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
