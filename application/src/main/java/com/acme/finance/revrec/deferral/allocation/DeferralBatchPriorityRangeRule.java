package com.acme.finance.revrec.deferral.allocation;

import java.util.ArrayList;
import java.util.List;

public record DeferralBatchPriorityRangeRule(int min, int max) implements DeferralBatchRule {
    @Override
    public List<String> check(DeferralBatch item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
