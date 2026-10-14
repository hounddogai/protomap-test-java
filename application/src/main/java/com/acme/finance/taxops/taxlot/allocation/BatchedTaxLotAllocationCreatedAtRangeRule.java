package com.acme.finance.taxops.taxlot.allocation;

import java.util.ArrayList;
import java.util.List;

public record BatchedTaxLotAllocationCreatedAtRangeRule(int min, int max) implements BatchedTaxLotAllocationRule {
    @Override
    public List<String> check(BatchedTaxLotAllocation item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
