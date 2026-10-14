package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public record ProvisionBaselineAttemptsRangeRule(int min, int max) implements ProvisionBaselineRule {
    @Override
    public List<String> check(ProvisionBaseline item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
