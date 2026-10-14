package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureBundleEndsAtRangeRule(int min, int max) implements AdaptiveExposureBundleRule {
    @Override
    public List<String> check(AdaptiveExposureBundle item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
