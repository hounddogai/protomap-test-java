package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallAssignmentDurationMinutesRangeRule(int min, int max) implements CapitalCallAssignmentRule {
    @Override
    public List<String> check(CapitalCallAssignment item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
