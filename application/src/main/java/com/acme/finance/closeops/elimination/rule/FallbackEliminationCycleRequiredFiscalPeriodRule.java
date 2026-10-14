package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackEliminationCycleRequiredFiscalPeriodRule(String message) implements FallbackEliminationCycleRule {
    @Override
    public List<String> check(FallbackEliminationCycle item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
