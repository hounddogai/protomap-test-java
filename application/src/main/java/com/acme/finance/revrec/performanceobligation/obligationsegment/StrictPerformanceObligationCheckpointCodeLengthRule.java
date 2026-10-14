package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record StrictPerformanceObligationCheckpointCodeLengthRule(
        int maxLength) implements StrictPerformanceObligationCheckpointRule {
    @Override
    public List<String> check(StrictPerformanceObligationCheckpoint item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
