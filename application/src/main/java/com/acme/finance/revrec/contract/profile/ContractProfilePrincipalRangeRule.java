package com.acme.finance.revrec.contract.profile;

import java.util.ArrayList;
import java.util.List;

public record ContractProfilePrincipalRangeRule(double min, double max) implements ContractProfileRule {
    @Override
    public List<String> check(ContractProfile item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
