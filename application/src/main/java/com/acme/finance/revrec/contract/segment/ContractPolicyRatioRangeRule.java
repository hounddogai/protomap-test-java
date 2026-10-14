package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record ContractPolicyRatioRangeRule(double min, double max) implements ContractPolicyRule {
    @Override
    public List<String> check(ContractPolicy item) {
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
