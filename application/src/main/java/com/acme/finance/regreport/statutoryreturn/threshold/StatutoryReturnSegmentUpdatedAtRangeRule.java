package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnSegmentUpdatedAtRangeRule(int min, int max) implements StatutoryReturnSegmentRule {
    @Override
    public List<String> check(StatutoryReturnSegment item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
