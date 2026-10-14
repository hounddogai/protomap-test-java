package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationThresholdVisibleGuardRule(int limit) implements CappedAllocationThresholdRule {
    @Override
    public List<String> check(CappedAllocationThreshold item) {
        if (item.isVisible() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while visible", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
