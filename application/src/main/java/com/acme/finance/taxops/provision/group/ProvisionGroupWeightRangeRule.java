package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public record ProvisionGroupWeightRangeRule(double min, double max) implements ProvisionGroupRule {
    @Override
    public List<String> check(ProvisionGroup item) {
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
