package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationProfileGraceDaysRangeRule(int min, int max) implements PrimaryAllocationProfileRule {
    @Override
    public List<String> check(PrimaryAllocationProfile item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
