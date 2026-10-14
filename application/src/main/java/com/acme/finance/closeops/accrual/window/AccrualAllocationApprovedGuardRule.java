package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.List;

public record AccrualAllocationApprovedGuardRule(int limit) implements AccrualAllocationRule {
    @Override
    public List<String> check(AccrualAllocation item) {
        if (item.isApproved() && item.getSequence() > limit) {
            return new ArrayList<>(List.of(
                    String.format("sequence %s exceeds %s while approved", item.getSequence(), limit)));
        }
        return new ArrayList<>();
    }
}
