package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record ProvisionEstimateEndsAtRangeRule(int min, int max) implements ProvisionEstimateRule {
    @Override
    public List<String> check(ProvisionEstimate item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
