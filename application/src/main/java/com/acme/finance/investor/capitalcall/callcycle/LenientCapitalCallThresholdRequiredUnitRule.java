package com.acme.finance.investor.capitalcall.callcycle;

import java.util.ArrayList;
import java.util.List;

public record LenientCapitalCallThresholdRequiredUnitRule(String message) implements LenientCapitalCallThresholdRule {
    @Override
    public List<String> check(LenientCapitalCallThreshold item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
