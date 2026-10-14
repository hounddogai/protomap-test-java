package com.acme.finance.cashmgmt.sweep.batch;

import java.util.ArrayList;
import java.util.List;

public record SweepBatchRequiredNameRule(String message) implements SweepBatchRule {
    @Override
    public List<String> check(SweepBatch item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
