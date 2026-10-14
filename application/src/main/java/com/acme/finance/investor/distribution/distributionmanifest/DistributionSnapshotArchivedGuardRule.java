package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record DistributionSnapshotArchivedGuardRule(int limit) implements DistributionSnapshotRule {
    @Override
    public List<String> check(DistributionSnapshot item) {
        if (item.isArchived() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while archived", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
