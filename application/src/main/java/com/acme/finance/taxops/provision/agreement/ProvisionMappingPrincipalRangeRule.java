package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;

public record ProvisionMappingPrincipalRangeRule(double min, double max) implements ProvisionMappingRule {
    @Override
    public List<String> check(ProvisionMapping item) {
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
