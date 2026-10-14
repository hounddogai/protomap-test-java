package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public record SeasonalContractAllocationFxRateRangeRule(
        double min,
        double max) implements SeasonalContractAllocationRule {
    @Override
    public List<String> check(SeasonalContractAllocation item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
