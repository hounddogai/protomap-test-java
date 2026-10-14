package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ProvisionOverrideCeilingRangeRule(double min, double max) implements ProvisionOverrideRule {
    @Override
    public List<String> check(ProvisionOverride item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
