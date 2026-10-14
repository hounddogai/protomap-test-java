package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public record ProvisionProfileApprovalLimitRangeRule(double min, double max) implements ProvisionProfileRule {
    @Override
    public List<String> check(ProvisionProfile item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
