package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanCheckpointRequiredLocaleRule(
        String message) implements PendingHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(PendingHeadcountPlanCheckpoint item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
