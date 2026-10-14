package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public record FilingTargetCapacityRangeRule(int min, int max) implements FilingTargetRule {
    @Override
    public List<String> check(FilingTarget item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
