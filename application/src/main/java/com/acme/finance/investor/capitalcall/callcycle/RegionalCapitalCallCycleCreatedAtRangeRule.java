package com.acme.finance.investor.capitalcall.callcycle;

import java.util.ArrayList;
import java.util.List;

public record RegionalCapitalCallCycleCreatedAtRangeRule(int min, int max) implements RegionalCapitalCallCycleRule {
    @Override
    public List<String> check(RegionalCapitalCallCycle item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
