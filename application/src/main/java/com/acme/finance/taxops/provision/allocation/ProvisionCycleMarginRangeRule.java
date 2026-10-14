package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionCycleMarginRangeRule(double min, double max) implements ProvisionCycleRule {
    @Override
    public List<String> check(ProvisionCycle item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
