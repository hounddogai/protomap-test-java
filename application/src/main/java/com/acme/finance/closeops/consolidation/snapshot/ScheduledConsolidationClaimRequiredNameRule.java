package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationClaimRequiredNameRule(String message) implements ScheduledConsolidationClaimRule {
    @Override
    public List<String> check(ScheduledConsolidationClaim item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
