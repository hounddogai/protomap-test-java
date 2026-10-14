package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;

public record TieredSweepCycleActiveGuardRule(int limit) implements TieredSweepCycleRule {
    @Override
    public List<String> check(TieredSweepCycle item) {
        if (item.isActive() && item.getRevision() > limit) {
            return new ArrayList<>(List.of(
                    String.format("revision %s exceeds %s while active", item.getRevision(), limit)));
        }
        return new ArrayList<>();
    }
}
