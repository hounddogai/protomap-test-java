package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureAllocationSequenceRangeRule(int min, int max) implements TieredExposureAllocationRule {
    @Override
    public List<String> check(TieredExposureAllocation item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
