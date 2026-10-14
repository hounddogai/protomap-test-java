package com.acme.finance.revrec.contract.rule;

import java.util.ArrayList;
import java.util.List;

public record ContractRuleTaxRateRangeRule(double min, double max) implements ContractRuleRule {
    @Override
    public List<String> check(ContractRule item) {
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
