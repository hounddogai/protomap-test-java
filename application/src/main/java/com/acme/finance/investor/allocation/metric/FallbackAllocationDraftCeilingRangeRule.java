package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationDraftCeilingRangeRule(double min, double max) implements FallbackAllocationDraftRule {
    @Override
    public List<String> check(FallbackAllocationDraft item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
