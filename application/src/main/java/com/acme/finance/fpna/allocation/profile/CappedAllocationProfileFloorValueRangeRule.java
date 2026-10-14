package com.acme.finance.fpna.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationProfileFloorValueRangeRule(
        double min,
        double max) implements CappedAllocationProfileRule {
    @Override
    public List<String> check(CappedAllocationProfile item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
