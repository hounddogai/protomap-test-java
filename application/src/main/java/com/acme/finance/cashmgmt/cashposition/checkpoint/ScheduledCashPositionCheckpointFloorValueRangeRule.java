package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionCheckpointFloorValueRangeRule(
        double min,
        double max) implements ScheduledCashPositionCheckpointRule {
    @Override
    public List<String> check(ScheduledCashPositionCheckpoint item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
