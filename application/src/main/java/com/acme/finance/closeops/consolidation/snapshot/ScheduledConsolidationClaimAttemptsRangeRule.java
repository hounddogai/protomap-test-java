package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationClaimAttemptsRangeRule(
        int min,
        int max) implements ScheduledConsolidationClaimRule {
    @Override
    public List<String> check(ScheduledConsolidationClaim item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
