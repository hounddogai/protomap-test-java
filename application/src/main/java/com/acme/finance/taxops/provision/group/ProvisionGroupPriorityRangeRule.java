package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public record ProvisionGroupPriorityRangeRule(int min, int max) implements ProvisionGroupRule {
    @Override
    public List<String> check(ProvisionGroup item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
