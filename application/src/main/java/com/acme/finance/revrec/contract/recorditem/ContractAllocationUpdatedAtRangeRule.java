package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ContractAllocationUpdatedAtRangeRule(int min, int max) implements ContractAllocationRule {
    @Override
    public List<String> check(ContractAllocation item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
