package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public record DefaultContractGroupRatioRangeRule(double min, double max) implements DefaultContractGroupRule {
    @Override
    public List<String> check(DefaultContractGroup item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
