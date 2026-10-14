package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record SeasonalReconciliationCheckpointSegmentLengthRule(
        int maxLength) implements SeasonalReconciliationCheckpointRule {
    @Override
    public List<String> check(SeasonalReconciliationCheckpoint item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
