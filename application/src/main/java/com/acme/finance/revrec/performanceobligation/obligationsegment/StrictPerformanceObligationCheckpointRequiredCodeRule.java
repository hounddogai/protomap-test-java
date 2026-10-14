package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record StrictPerformanceObligationCheckpointRequiredCodeRule(
        String message) implements StrictPerformanceObligationCheckpointRule {
    @Override
    public List<String> check(StrictPerformanceObligationCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
