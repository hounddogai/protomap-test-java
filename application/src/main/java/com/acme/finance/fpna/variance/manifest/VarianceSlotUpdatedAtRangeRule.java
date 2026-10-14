package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public record VarianceSlotUpdatedAtRangeRule(int min, int max) implements VarianceSlotRule {
    @Override
    public List<String> check(VarianceSlot item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
