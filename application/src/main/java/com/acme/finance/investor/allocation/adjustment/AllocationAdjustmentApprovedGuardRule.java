package com.acme.finance.investor.allocation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AllocationAdjustmentApprovedGuardRule(double limit) implements AllocationAdjustmentRule {
    @Override
    public List<String> check(AllocationAdjustment item) {
        if (item.isApproved() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while approved", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
