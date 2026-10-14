package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationClaimRequiredDescriptionRule(
        String message) implements ScheduledConsolidationClaimRule {
    @Override
    public List<String> check(ScheduledConsolidationClaim item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
