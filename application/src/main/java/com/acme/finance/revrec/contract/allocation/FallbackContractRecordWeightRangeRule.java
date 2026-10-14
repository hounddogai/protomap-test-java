package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackContractRecordWeightRangeRule(double min, double max) implements FallbackContractRecordRule {
    @Override
    public List<String> check(FallbackContractRecord item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
