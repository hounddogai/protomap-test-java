package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;

public record PendingNexusMappingThresholdRangeRule(double min, double max) implements PendingNexusMappingRule {
    @Override
    public List<String> check(PendingNexusMapping item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
