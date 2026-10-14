package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record LenientProvisionCycleCeilingRangeRule(double min, double max) implements LenientProvisionCycleRule {
    @Override
    public List<String> check(LenientProvisionCycle item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
