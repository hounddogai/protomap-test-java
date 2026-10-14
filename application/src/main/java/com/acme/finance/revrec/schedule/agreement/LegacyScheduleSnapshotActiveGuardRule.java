package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleSnapshotActiveGuardRule(double limit) implements LegacyScheduleSnapshotRule {
    @Override
    public List<String> check(LegacyScheduleSnapshot item) {
        if (item.isActive() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while active", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
