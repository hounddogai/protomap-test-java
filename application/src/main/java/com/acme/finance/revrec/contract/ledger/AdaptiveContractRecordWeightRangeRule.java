package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveContractRecordWeightRangeRule(double min, double max) implements AdaptiveContractRecordRule {
    @Override
    public List<String> check(AdaptiveContractRecord item) {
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
