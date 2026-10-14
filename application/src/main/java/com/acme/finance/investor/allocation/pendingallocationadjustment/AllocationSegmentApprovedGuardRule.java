package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record AllocationSegmentApprovedGuardRule(double limit) implements AllocationSegmentRule {
    @Override
    public List<String> check(AllocationSegment item) {
        if (item.isApproved() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while approved", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}
