package com.acme.finance.taxops.taxlot.allocation;

import java.util.ArrayList;
import java.util.List;

public record BatchedTaxLotAllocationCeilingRangeRule(double min, double max) implements BatchedTaxLotAllocationRule {
    @Override
    public List<String> check(BatchedTaxLotAllocation item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
