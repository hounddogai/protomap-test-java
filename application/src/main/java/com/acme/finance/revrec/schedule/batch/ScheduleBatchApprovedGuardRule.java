package com.acme.finance.revrec.schedule.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduleBatchApprovedGuardRule(double limit) implements ScheduleBatchRule {
    @Override
    public List<String> check(ScheduleBatch item) {
        if (item.isApproved() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while approved", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
