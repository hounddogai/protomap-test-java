package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.List;

public record ContractTierValueDateRangeRule(int min, int max) implements ContractTierRule {
    @Override
    public List<String> check(ContractTier item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
