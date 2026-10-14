package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public record SeasonalContractAllocationStartsAtRangeRule(int min, int max) implements SeasonalContractAllocationRule {
    @Override
    public List<String> check(SeasonalContractAllocation item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
