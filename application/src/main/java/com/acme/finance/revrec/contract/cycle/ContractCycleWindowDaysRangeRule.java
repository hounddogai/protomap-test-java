package com.acme.finance.revrec.contract.cycle;

import java.util.ArrayList;
import java.util.List;

public record ContractCycleWindowDaysRangeRule(int min, int max) implements ContractCycleRule {
    @Override
    public List<String> check(ContractCycle item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
