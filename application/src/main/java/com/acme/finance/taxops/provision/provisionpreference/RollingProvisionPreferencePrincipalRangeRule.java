package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public record RollingProvisionPreferencePrincipalRangeRule(
        double min,
        double max) implements RollingProvisionPreferenceRule {
    @Override
    public List<String> check(RollingProvisionPreference item) {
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
