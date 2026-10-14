package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCovenantAuditDurationMinutesRangeRule(int min, int max) implements ScheduledCovenantAuditRule {
    @Override
    public List<String> check(ScheduledCovenantAudit item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
