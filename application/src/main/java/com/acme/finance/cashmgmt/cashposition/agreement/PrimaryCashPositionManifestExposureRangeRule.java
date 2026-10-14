package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCashPositionManifestExposureRangeRule(
        double min,
        double max) implements PrimaryCashPositionManifestRule {
    @Override
    public List<String> check(PrimaryCashPositionManifest item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
