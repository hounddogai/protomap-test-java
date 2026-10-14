package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record SeasonalReconciliationCheckpointBookingDateRangeRule(
        int min,
        int max) implements SeasonalReconciliationCheckpointRule {
    @Override
    public List<String> check(SeasonalReconciliationCheckpoint item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
