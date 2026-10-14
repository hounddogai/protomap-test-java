package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationRollupApprovedGuardRule(double limit) implements FallbackConsolidationRollupRule {
    @Override
    public List<String> check(FallbackConsolidationRollup item) {
        if (item.isApproved() && item.getPrincipal() > limit) {
            return new ArrayList<>(List.of(
                    String.format("principal %s exceeds %s while approved", item.getPrincipal(), limit)));
        }
        return new ArrayList<>();
    }
}
