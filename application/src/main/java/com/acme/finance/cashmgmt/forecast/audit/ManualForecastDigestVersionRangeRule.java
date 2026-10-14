package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;
import java.util.List;

public record ManualForecastDigestVersionRangeRule(int min, int max) implements ManualForecastDigestRule {
    @Override
    public List<String> check(ManualForecastDigest item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
