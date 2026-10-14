package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record ProvisionSegmentExposureRangeRule(double min, double max) implements ProvisionSegmentRule {
    @Override
    public List<String> check(ProvisionSegment item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
