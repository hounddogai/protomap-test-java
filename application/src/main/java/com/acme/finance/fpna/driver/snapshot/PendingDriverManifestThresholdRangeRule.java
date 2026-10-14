package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverManifestThresholdRangeRule(double min, double max) implements PendingDriverManifestRule {
    @Override
    public List<String> check(PendingDriverManifest item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
