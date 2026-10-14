package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAllocationBundleApprovedGuardRule(double limit) implements SeasonalAllocationBundleRule {
    @Override
    public List<String> check(SeasonalAllocationBundle item) {
        if (item.isApproved() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while approved", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}
