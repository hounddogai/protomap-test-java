package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationSnapshotRequiredCodeRule(
        String message) implements PerformanceObligationSnapshotRule {
    @Override
    public List<String> check(PerformanceObligationSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
