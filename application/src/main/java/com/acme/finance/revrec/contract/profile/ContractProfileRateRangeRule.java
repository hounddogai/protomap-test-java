package com.acme.finance.revrec.contract.profile;

import java.util.ArrayList;
import java.util.List;

public record ContractProfileRateRangeRule(double min, double max) implements ContractProfileRule {
    @Override
    public List<String> check(ContractProfile item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
