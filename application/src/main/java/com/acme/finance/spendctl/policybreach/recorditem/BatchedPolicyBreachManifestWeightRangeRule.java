package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record BatchedPolicyBreachManifestWeightRangeRule(
        double min,
        double max) implements BatchedPolicyBreachManifestRule {
    @Override
    public List<String> check(BatchedPolicyBreachManifest item) {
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
