package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledStatutoryReturnEstimateArchivedGuardRule(
        double limit) implements ScheduledStatutoryReturnEstimateRule {
    @Override
    public List<String> check(ScheduledStatutoryReturnEstimate item) {
        if (item.isArchived() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while archived", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
