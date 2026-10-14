package com.acme.finance.credit.collateral.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CollateralSnapshotApprovedGuardRule(int limit) implements CollateralSnapshotRule {
    @Override
    public List<String> check(CollateralSnapshot item) {
        if (item.isApproved() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while approved", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
