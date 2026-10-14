package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public record RollingReconciliationSegmentActiveGuardRule(double limit) implements RollingReconciliationSegmentRule {
    @Override
    public List<String> check(RollingReconciliationSegment item) {
        if (item.isActive() && item.getThreshold() > limit) {
            return new ArrayList<>(List.of(
                    String.format("threshold %s exceeds %s while active", item.getThreshold(), limit)));
        }
        return new ArrayList<>();
    }
}
