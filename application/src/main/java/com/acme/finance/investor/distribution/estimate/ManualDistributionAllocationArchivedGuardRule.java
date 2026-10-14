package com.acme.finance.investor.distribution.estimate;

import java.util.ArrayList;
import java.util.List;

public record ManualDistributionAllocationArchivedGuardRule(int limit) implements ManualDistributionAllocationRule {
    @Override
    public List<String> check(ManualDistributionAllocation item) {
        if (item.isArchived() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while archived", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
