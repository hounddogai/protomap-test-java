package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxLotCheckpointPinnedGuardRule(int limit) implements ScheduledTaxLotCheckpointRule {
    @Override
    public List<String> check(ScheduledTaxLotCheckpoint item) {
        if (item.isPinned() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while pinned", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
