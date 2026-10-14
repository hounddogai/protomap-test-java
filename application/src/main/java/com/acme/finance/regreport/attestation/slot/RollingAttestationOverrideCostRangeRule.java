package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public record RollingAttestationOverrideCostRangeRule(
        double min,
        double max) implements RollingAttestationOverrideRule {
    @Override
    public List<String> check(RollingAttestationOverride item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
