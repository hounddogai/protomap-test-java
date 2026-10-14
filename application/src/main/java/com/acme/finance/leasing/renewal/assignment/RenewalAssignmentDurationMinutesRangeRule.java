package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public record RenewalAssignmentDurationMinutesRangeRule(int min, int max) implements RenewalAssignmentRule {
    @Override
    public List<String> check(RenewalAssignment item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
