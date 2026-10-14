package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseSnapshotApprovedGuardRule(double limit) implements PrimaryRightOfUseSnapshotRule {
    @Override
    public List<String> check(PrimaryRightOfUseSnapshot item) {
        if (item.isApproved() && item.getCeiling() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ceiling %s exceeds %s while approved", item.getCeiling(), limit)));
        }
        return new ArrayList<>();
    }
}
