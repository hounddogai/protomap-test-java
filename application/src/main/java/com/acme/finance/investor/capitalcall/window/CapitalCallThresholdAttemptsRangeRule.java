package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallThresholdAttemptsRangeRule(int min, int max) implements CapitalCallThresholdRule {
    @Override
    public List<String> check(CapitalCallThreshold item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
