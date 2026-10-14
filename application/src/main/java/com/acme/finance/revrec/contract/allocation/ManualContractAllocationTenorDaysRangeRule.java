package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public record ManualContractAllocationTenorDaysRangeRule(int min, int max) implements ManualContractAllocationRule {
    @Override
    public List<String> check(ManualContractAllocation item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
