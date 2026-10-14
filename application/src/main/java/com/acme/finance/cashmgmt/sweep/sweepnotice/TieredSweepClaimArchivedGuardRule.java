package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record TieredSweepClaimArchivedGuardRule(double limit) implements TieredSweepClaimRule {
    @Override
    public List<String> check(TieredSweepClaim item) {
        if (item.isArchived() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while archived", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
