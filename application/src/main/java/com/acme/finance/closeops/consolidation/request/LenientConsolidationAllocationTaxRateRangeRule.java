package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public record LenientConsolidationAllocationTaxRateRangeRule(
        double min,
        double max) implements LenientConsolidationAllocationRule {
    @Override
    public List<String> check(LenientConsolidationAllocation item) {
        double value = item.getTaxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tax rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tax rate %s is above %s", value, max));
        }
        return problems;
    }
}
