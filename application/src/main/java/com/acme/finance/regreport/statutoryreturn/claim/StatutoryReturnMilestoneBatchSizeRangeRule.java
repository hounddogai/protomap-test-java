package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnMilestoneBatchSizeRangeRule(int min, int max) implements StatutoryReturnMilestoneRule {
    @Override
    public List<String> check(StatutoryReturnMilestone item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
