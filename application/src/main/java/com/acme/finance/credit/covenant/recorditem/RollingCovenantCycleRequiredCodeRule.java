package com.acme.finance.credit.covenant.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingCovenantCycleRequiredCodeRule(String message) implements RollingCovenantCycleRule {
    @Override
    public List<String> check(RollingCovenantCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
